'use strict';

/**
 * 轻影 · 模拟支付服务端
 *
 * 目标：在还没有微信/支付宝商户资质时，先把「下单 → 收银台 → 支付回调 → 自动签发激活码」
 * 整条链路跑通。App 端只依赖这里统一的 HTTP 接口，等商户资质下来后替换 createOrder 即可。
 *
 * 运行：node server.js
 * 默认：http://0.0.0.0:8787
 *
 * 接口：
 *   POST /api/order            {plan:1|2|3|4, channel:"wechat"|"alipay"}
 *   GET  /pay/:orderId         模拟收银台（浏览器打开）
 *   POST /pay/:orderId/pay     模拟支付成功（收银台按钮提交）
 *   GET  /api/order/:orderId   查询订单：pending / paid（paid 时返回激活码）
 *   GET  /result/:orderId      支付结果页
 *
 * 真实支付接入点见文件末尾 createRealOrder()。
 */

const http = require('http');
const crypto = require('crypto');
const { URL } = require('url');

const PORT = Number(process.env.PORT || 8787);
const BASE_URL = process.env.BASE_URL || ''; // 例如 https://pay.example.com，留空则用请求 Host

// 与 App 内 MemberStore.PLANS 保持一致
const PLANS = {
  1: { id: 1, name: '月会员', price: '9.9', days: 30 },
  2: { id: 2, name: '季会员', price: '19.9', days: 90 },
  3: { id: 3, name: '年会员', price: '59.9', days: 365 },
  4: { id: 4, name: '永久会员', price: '129', days: 0 },
};

// 与 App 内 MemberCodes 完全一致
const ALPHABET = '23456789ABCDEFGHJKLMNPQRSTUVWXYZ';
const HMAC_KEY = 'QY-MEMBER-2026-9f3a7c1e5b2d4f60';

function base32Encode(bytes) {
  let bits = '';
  for (const b of bytes) bits += b.toString(2).padStart(8, '0');
  let out = '';
  for (let i = 0; i < bits.length; i += 5) out += ALPHABET[parseInt(bits.slice(i, i + 5), 2)];
  return out;
}

function signPayload(payload6) {
  return crypto.createHmac('sha256', HMAC_KEY).update(payload6).digest().subarray(0, 4);
}

/** 生成与 App 兼容的激活码：QY + 16 位 base32，内容=版本/套餐/天数/序号/签名 */
function mintCode(planId, days, serial) {
  const buf = Buffer.alloc(10);
  buf[0] = 1;
  buf[1] = planId;
  buf.writeUInt16BE(days & 0xffff, 2);
  buf.writeUInt16BE(serial & 0xffff, 4);
  signPayload(buf.subarray(0, 6)).copy(buf, 6);
  const raw = base32Encode(buf);
  return `QY-${raw.slice(0, 4)}-${raw.slice(4, 8)}-${raw.slice(8, 12)}-${raw.slice(12, 16)}`;
}

/** 自检用：按 App 逻辑解析并校验签名 */
function parseCode(code) {
  let s = String(code || '').toUpperCase().replace(/[^0-9A-Z]/g, '');
  if (s.startsWith('QY')) s = s.slice(2);
  if (s.length !== 16) return null;
  let bits = '';
  for (const ch of s) {
    const idx = ALPHABET.indexOf(ch);
    if (idx < 0) return null;
    bits += idx.toString(2).padStart(5, '0');
  }
  const buf = Buffer.alloc(10);
  for (let i = 0; i < 10; i++) buf[i] = parseInt(bits.slice(i * 8, i * 8 + 8), 2);
  if (buf[0] !== 1) return null;
  const expect = signPayload(buf.subarray(0, 6));
  if (!expect.equals(buf.subarray(6, 10))) return null;
  return { plan: buf[1], days: buf.readUInt16BE(2), serial: buf.readUInt16BE(4) };
}

/** @type {Map<string, {id:string, plan:number, channel:string, status:string, code?:string, createdAt:number, paidAt?:number}>} */
const orders = new Map();

function newOrderId() {
  return crypto.randomBytes(8).toString('hex');
}

function publicBase(req) {
  if (BASE_URL) return BASE_URL.replace(/\/$/, '');
  const host = req.headers.host || `127.0.0.1:${PORT}`;
  const proto = (req.headers['x-forwarded-proto'] || 'http').split(',')[0];
  return `${proto}://${host}`;
}

function sendJson(res, code, data) {
  const body = JSON.stringify(data);
  res.writeHead(code, {
    'content-type': 'application/json; charset=utf-8',
    'content-length': Buffer.byteLength(body),
    'access-control-allow-origin': '*',
    'access-control-allow-headers': 'content-type',
    'access-control-allow-methods': 'GET,POST,OPTIONS',
  });
  res.end(body);
}

function sendHtml(res, code, html) {
  res.writeHead(code, { 'content-type': 'text/html; charset=utf-8' });
  res.end(html);
}

function readBody(req) {
  return new Promise((resolve) => {
    let raw = '';
    req.on('data', (c) => (raw += c));
    req.on('end', () => {
      if (!raw) return resolve({});
      try {
        resolve(JSON.parse(raw));
      } catch {
        resolve({});
      }
    });
  });
}

function page(title, inner) {
  return `<!doctype html><html lang="zh-CN"><meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>${title}</title>
<style>
  body{margin:0;background:#0b0e14;color:#e8eef8;font:15px/1.6 -apple-system,"PingFang SC",sans-serif;
       display:flex;min-height:100vh;align-items:center;justify-content:center;padding:24px}
  .card{width:100%;max-width:420px;background:#151a23;border:1px solid #242c39;border-radius:16px;padding:26px}
  h1{font-size:20px;margin:0 0 6px}
  p{color:#95a1b4;margin:6px 0}
  .price{font-size:30px;font-weight:700;color:#49e0c4;margin:14px 0}
  .row{display:flex;justify-content:space-between;padding:9px 0;border-bottom:1px dashed #242c39;font-size:14px}
  button{width:100%;margin-top:18px;padding:14px;border:0;border-radius:12px;font-size:15px;font-weight:700;
         background:linear-gradient(135deg,#7c8cff,#49e0c4);color:#08111a;cursor:pointer}
  .code{margin-top:14px;padding:14px;border-radius:10px;background:#0d121a;border:1px dashed #3a465c;
        font-family:ui-monospace,Menlo,monospace;letter-spacing:1px;word-break:break-all;color:#cfe6ff}
  .hint{font-size:12px;color:#6f7d92;margin-top:16px}
  .ok{color:#49e0c4}
</style>
<div class="card">${inner}</div></html>`;
}

const server = http.createServer(async (req, res) => {
  const url = new URL(req.url, `http://${req.headers.host || 'localhost'}`);
  const path = url.pathname;

  if (req.method === 'OPTIONS') return sendJson(res, 204, {});

  // 创建订单
  if (req.method === 'POST' && path === '/api/order') {
    const body = await readBody(req);
    const plan = PLANS[Number(body.plan)];
    if (!plan) return sendJson(res, 400, { ok: false, message: '套餐不存在' });
    const channel = body.channel === 'alipay' ? 'alipay' : 'wechat';
    const order = {
      id: newOrderId(),
      plan: plan.id,
      channel,
      status: 'pending',
      createdAt: Date.now(),
    };
    orders.set(order.id, order);
    return sendJson(res, 200, {
      ok: true,
      orderId: order.id,
      payUrl: `${publicBase(req)}/pay/${order.id}`,
      planName: plan.name,
      price: plan.price,
    });
  }

  // 查询订单
  if (req.method === 'GET' && path.startsWith('/api/order/')) {
    const id = path.slice('/api/order/'.length);
    const order = orders.get(id);
    if (!order) return sendJson(res, 404, { ok: false, message: '订单不存在' });
    const plan = PLANS[order.plan];
    return sendJson(res, 200, {
      ok: true,
      orderId: order.id,
      status: order.status,
      planName: plan.name,
      code: order.status === 'paid' ? order.code : null,
    });
  }

  // 模拟收银台
  if (req.method === 'GET' && path.startsWith('/pay/')) {
    const id = path.slice('/pay/'.length);
    const order = orders.get(id);
    if (!order) return sendHtml(res, 404, page('订单不存在', '<h1>订单不存在</h1><p>请回到 App 重新下单。</p>'));
    const plan = PLANS[order.plan];
    const paid = order.status === 'paid';
    return sendHtml(
      res,
      200,
      page(
        '轻影会员 · 收银台',
        `<h1>轻影会员</h1><p>${order.channel === 'alipay' ? '支付宝' : '微信支付'} · 模拟收银台</p>
         <div class="price">¥${plan.price}</div>
         <div class="row"><span>套餐</span><b>${plan.name}</b></div>
         <div class="row"><span>时长</span><b>${plan.days === 0 ? '长期有效' : plan.days + ' 天'}</b></div>
         <div class="row"><span>订单号</span><b>${order.id}</b></div>
         ${paid
           ? `<p class="ok" style="margin-top:16px">已支付，激活码：</p><div class="code">${order.code}</div>`
           : `<form method="post" action="/pay/${order.id}/pay"><button type="submit">模拟支付成功</button></form>
              <p class="hint">这是模拟环境，点击按钮不会产生真实扣款。接入真实商户后，此页替换为微信/支付宝收银台。</p>`}`
      )
    );
  }

  // 模拟支付回调
  if (req.method === 'POST' && path.startsWith('/pay/') && path.endsWith('/pay')) {
    const id = path.slice('/pay/'.length, -'/pay'.length);
    const order = orders.get(id);
    if (!order) return sendHtml(res, 404, page('订单不存在', '<h1>订单不存在</h1>'));
    if (order.status !== 'paid') {
      order.status = 'paid';
      order.paidAt = Date.now();
      order.code = mintCode(order.plan, PLANS[order.plan].days, Math.floor(Math.random() * 65535));
    }
    res.writeHead(302, { location: `/result/${order.id}` });
    return res.end();
  }

  if (req.method === 'GET' && path.startsWith('/result/')) {
    const id = path.slice('/result/'.length);
    const order = orders.get(id);
    if (!order || order.status !== 'paid') {
      return sendHtml(res, 404, page('结果', '<h1>订单未支付</h1><p>请回到 App 重试。</p>'));
    }
    const plan = PLANS[order.plan];
    return sendHtml(
      res,
      200,
      page(
        '支付成功',
        `<h1>支付成功</h1><p class="ok">${plan.name} 已开通</p>
         <p style="margin-top:14px">激活码（App 会自动读取，无需手动输入）：</p>
         <div class="code">${order.code}</div>
         <p class="hint">可以关闭本页面，回到轻影 App 查看会员状态。</p>`
      )
    );
  }

  sendJson(res, 404, { ok: false, message: 'not found' });
});

server.listen(PORT, '0.0.0.0', () => {
  // 启动自检：确认激活码算法与 App 端 parse 逻辑一致
  const demo = mintCode(3, 365, 1234);
  const parsed = parseCode(demo);
  console.log(`[qingying-pay] listening on http://0.0.0.0:${PORT}`);
  console.log(`[qingying-pay] 示例激活码 ${demo} ->`, parsed);
  if (!parsed || parsed.plan !== 3 || parsed.days !== 365) {
    console.error('[qingying-pay] 激活码自检失败');
    process.exit(1);
  }
});

/**
 * 真实支付接入点（商户资质下来后实现）：
 *
 * 微信支付（Native/H5）：
 *   POST https://api.mch.weixin.qq.com/v3/pay/transactions/native
 *   需要：mchid、appid、商户私钥、证书序列号、APIv3 密钥
 *   回调：POST /notify/wechat，验签后调用 markPaid(orderId)
 *
 * 支付宝（手机网站支付）：
 *   alipay.trade.wap.pay，需要 APPID、应用私钥、支付宝公钥
 *   回调：POST /notify/alipay，验签后调用 markPaid(orderId)
 *
 * 两者共同约定：支付成功 → markPaid() → 签发激活码 → App 轮询 /api/order/:id 取码。
 */
function createRealOrder() {
  throw new Error('尚未配置商户资质，请使用模拟支付');
}

function markPaid(orderId) {
  const order = orders.get(orderId);
  if (!order || order.status === 'paid') return;
  order.status = 'paid';
  order.paidAt = Date.now();
  order.code = mintCode(order.plan, PLANS[order.plan].days, Math.floor(Math.random() * 65535));
}
