import random

# Function to find gcd
def gcd(a, b):
    while b != 0:
        a, b = b, a % b
    return a

# Function to find modular inverse
def mod_inverse(e, phi):
    for d in range(3, phi):
        if (d * e) % phi == 1:
            return d
    return None

# Function to check prime number
def is_prime(num):
    if num < 2:
        return False
    for i in range(2, int(num**0.5) + 1):
        if num % i == 0:
            return False
    return True

# Generate two random prime numbers
def generate_prime():
    while True:
        num = random.randint(50, 200)
        if is_prime(num):
            return num
# RSA key generation
def generate_keys():
    p = generate_prime()
    q = generate_prime()
    while p == q:
        q = generate_prime()
    n = p * q
    phi = (p - 1) * (q - 1)
    e = random.randrange(2, phi)
    while gcd(e, phi) != 1:
        e = random.randrange(2, phi)
    d = mod_inverse(e, phi)
    return ((e, n), (d, n), p, q)

# Encryption
def encrypt(msg, public_key):
    e, n = public_key
    cipher = [pow(ord(char), e, n) for char in msg]
    return cipher

# Decryption
def decrypt(cipher, private_key):
    d, n = private_key
    plain = [chr(pow(char, d, n)) for char in cipher]
    return ''.join(plain)


# Main
public_key, private_key, p, q = generate_keys()
print("Prime numbers (p, q):", p, q)
print("Public Key:", public_key)
print("Private Key:", private_key)

message = "HELLO"
print("\nOriginal Message:", message)
cipher = encrypt(message, public_key)
print("Encrypted Message:", cipher)

decrypted = decrypt(cipher, private_key)
print("Decrypted Message:", decrypted)
