#!/usr/bin/env python3
"""Compile every Kotlin Regex(...) literal with ICU (the engine Android uses).

The JVM accepts some patterns that ICU rejects (e.g. an unescaped '}'), which
compile fine in CI but crash on the device. Run before every release:
    python3 tools/check_regex_icu.py
Needs libicu (present on Debian/Raspberry Pi OS). Exit code 1 on any failure.
"""
import ctypes, glob, os, re, sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
lib_dir = "/usr/lib/aarch64-linux-gnu" if os.path.exists("/usr/lib/aarch64-linux-gnu") else "/usr/lib/x86_64-linux-gnu"
i18n = sorted(glob.glob(f"{lib_dir}/libicui18n.so.*[0-9]"))[-1]
ver = re.search(r"\.so\.(\d+)", i18n).group(1)
lib = ctypes.CDLL(i18n)
uc = ctypes.CDLL(sorted(glob.glob(f"{lib_dir}/libicuuc.so.{ver}*"))[0])
op = getattr(lib, f"uregex_open_{ver}")
op.restype = ctypes.c_void_p
op.argtypes = [ctypes.c_void_p, ctypes.c_int32, ctypes.c_uint32, ctypes.c_void_p, ctypes.POINTER(ctypes.c_int)]
ename = getattr(uc, f"u_errorName_{ver}")
ename.restype = ctypes.c_char_p


def err(p):
    b = p.encode("utf-16-le")
    buf = ctypes.create_string_buffer(b + b"\0\0")
    st = ctypes.c_int(0)
    op(buf, len(p), 0, ctypes.create_string_buffer(64), ctypes.byref(st))
    return ename(st.value).decode()


n = bad = 0
for fn in glob.glob(os.path.join(ROOT, "app/src/**/*.kt"), recursive=True):
    src = open(fn, encoding="utf-8").read()
    pats = [m.group(1) for m in re.finditer(r'Regex\(\s*"""(.*?)"""', src, re.S)]
    pats += [bytes(m.group(1), "utf-8").decode("unicode_escape")
             for m in re.finditer(r'Regex\(\s*"(?!")((?:[^"\\]|\\.)+)"', src)]
    for p in pats:
        n += 1
        e = err(p)
        if e != "U_ZERO_ERROR":
            bad += 1
            print(f"FEHLER {os.path.relpath(fn, ROOT)}: {p!r} -> {e}")
print(f"{n} Regex mit ICU {ver} geprüft, {bad} fehlerhaft")
sys.exit(1 if bad else 0)
