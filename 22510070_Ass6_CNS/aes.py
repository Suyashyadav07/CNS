from Crypto.Cipher import AES
from Crypto.Random import get_random_bytes
from Crypto.Util.Padding import pad, unpad
from binascii import hexlify, unhexlify

def make_key_from_text(s, size):
    b = s.encode('utf-8')
    if len(b) >= size:
        return b[:size]
    else:
        return b + b'0' * (size - len(b))

def make_key_from_hex(h, size):
    try:
        b = unhexlify(h)
    except Exception:
        return None
    if len(b) >= size:
        return b[:size]
    else:
        return b + b'\x00' * (size - len(b))

def get_key(size):
    print("Choose key input type:")
    print("1) ASCII text (will pad/trim to required length)")
    print("2) HEX string (will pad/trim to required length)")
    t = input("Enter 1 or 2: ").strip()
    if t == "1":
        s = input("Enter key text: ")
        return make_key_from_text(s, size)
    elif t == "2":
        h = input("Enter key hex: ")
        k = make_key_from_hex(h.strip(), size)
        if k is None:
            print("Bad hex string.")
            return None
        return k
    else:
        print("Wrong choice")
        return None

print("AES Demo (CBC mode)")
print("Key sizes: 1) 128-bit  2) 192-bit  3) 256-bit")
kchoice = input("Choose key size (1/2/3): ").strip()
if kchoice == "1":
    ksize = 16
elif kchoice == "2":
    ksize = 24
elif kchoice == "3":
    ksize = 32
else:
    print("Invalid choice, defaulting to 128-bit")
    ksize = 16

key = get_key(ksize)
if key is None:
    print("Key error. Exiting.")
    exit()

pt = input("Enter plaintext: ")

iv = get_random_bytes(16)
cipher = AES.new(key, AES.MODE_CBC, iv)
ct = cipher.encrypt(pad(pt.encode('utf-8'), 16))

print("\n--- Output ---")
print("Key (hex):", hexlify(key).decode())
print("IV  (hex):", hexlify(iv).decode())
print("Ciphertext (hex):", hexlify(ct).decode())

cipher2 = AES.new(key, AES.MODE_CBC, iv)
try:
    pt_back = unpad(cipher2.decrypt(ct), 16).decode('utf-8', errors='ignore')
except Exception as e:
    pt_back = "<decryption error>"

print("Decrypted plaintext:", pt_back)
