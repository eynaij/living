#!/usr/bin/env python3
"""轻影会员激活码生成器（与 App 内 MemberCodes.java 使用同一密钥与编码规则）。

用法：
  python3 member-codegen.py --plan year --count 10
  python3 member-codegen.py --plan lifetime --count 5 --csv codes.csv

套餐：month(30天) quarter(90天) year(365天) lifetime(永久)
每个码只能在一个账号上激活一次，请自行记录已售出的码。
"""
import argparse
import csv
import hashlib
import hmac
import secrets

SECRET = b"QY-MEMBER-2026-9f3a7c1e5b2d4f60"
ALPHABET = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ"
VERSION = 1
PLANS = {
    "month": (1, 30, "月会员", "9.9"),
    "quarter": (2, 90, "季会员", "19.9"),
    "year": (3, 365, "年会员", "59.9"),
    "lifetime": (4, 0, "永久会员", "129"),
}


def encode_16(data10):
    bits = "".join(f"{b:08b}" for b in data10)
    chars = [ALPHABET[int(bits[i:i + 5], 2)] for i in range(0, 80, 5)]
    text = "".join(chars)
    return text[:4] + "-" + text[4:8] + "-" + text[8:12] + "-" + text[12:16]


def make_code(plan):
    plan_id, days, _, _ = PLANS[plan]
    serial = secrets.randbelow(65536)
    payload = bytes([VERSION, plan_id, (days >> 8) & 0xFF, days & 0xFF,
                     (serial >> 8) & 0xFF, serial & 0xFF])
    sig = hmac.new(SECRET, payload, hashlib.sha256).digest()[:4]
    return "QY-" + encode_16(payload + sig)


def verify(code):
    compact = "".join(c for c in code.upper() if c.isalnum())
    if compact.startswith("QY"):
        compact = compact[2:]
    bits = ""
    for ch in compact:
        bits += f"{ALPHABET.index(ch):05b}"
    data = bytes(int(bits[i:i + 8], 2) for i in range(0, 80, 8))
    payload, sig = data[:6], data[6:]
    expect = hmac.new(SECRET, payload, hashlib.sha256).digest()[:4]
    if payload[0] != VERSION or expect != sig:
        return None
    days = (payload[2] << 8) | payload[3]
    return payload[1], days


def main():
    parser = argparse.ArgumentParser(description="生成轻影会员激活码")
    parser.add_argument("--plan", required=True, choices=sorted(PLANS.keys()))
    parser.add_argument("--count", type=int, default=1)
    parser.add_argument("--csv", default="")
    args = parser.parse_args()

    _, _, name, price = PLANS[args.plan]
    codes = [make_code(args.plan) for _ in range(max(1, args.count))]
    for code in codes:
        plan_id, days = verify(code)
        assert plan_id == PLANS[args.plan][0] and days == PLANS[args.plan][1], code
        print(code)

    if args.csv:
        with open(args.csv, "a", newline="", encoding="utf-8") as fp:
            writer = csv.writer(fp)
            for code in codes:
                writer.writerow([code, name, price, args.plan])
        print(f"已追加 {len(codes)} 条到 {args.csv}")


if __name__ == "__main__":
    main()
