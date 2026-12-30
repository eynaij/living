import struct, sys, hashlib

def read_lp(buf, off):
    ln = struct.unpack("<I", buf[off:off + 4])[0]
    return buf[off + 4:off + 4 + ln], off + 4 + ln

def find_pairs(data):
    idx = data.rfind(b"APK Sig Block 42")
    if idx < 0:
        raise SystemExit("no APK Signing Block")
    size2 = struct.unpack("<Q", data[idx - 8:idx])[0]
    start = idx + 16 - (size2 + 8)
    pairs = data[start + 8: idx - 8]
    out = {}
    i = 0
    while i < len(pairs):
        ln = struct.unpack("<Q", pairs[i:i + 8])[0]
        i += 8
        pid = struct.unpack("<I", pairs[i:i + 4])[0]
        i += 4
        out[pid] = pairs[i:i + ln - 4]
        i += ln - 4
    return out

def first_cert(block):
    signers, _ = read_lp(block, 0)
    signer, _ = read_lp(signers, 0)
    signed, _ = read_lp(signer, 0)
    _, off = read_lp(signed, 0)          # digests
    certs, _ = read_lp(signed, off)      # certificates
    cert, _ = read_lp(certs, 0)
    return cert

data = open(sys.argv[1], "rb").read()
pairs = find_pairs(data)
seen = False
for pid, name in ((0x7109871A, "v2"), (0xF05368C0, "v3")):
    if pid in pairs:
        cert = first_cert(pairs[pid])
        print(name, hashlib.sha256(cert).hexdigest())
        seen = True
if not seen:
    print("no v2/v3 block")
