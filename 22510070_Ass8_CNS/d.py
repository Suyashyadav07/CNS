import random
# Function to find primitive roots (for understanding)
def is_primitive_root(g, p):
    # required_set = {num for num in range(1, p) if gcd(num, p) == 1}
    # actual_set = {pow(g, powers, p) for powers in range(1, p)}
    # return required_set == actual_set
    return True # Placeholder for a simplified implementation

# Function to find gcd
def gcd(a, b):
    while b:
        a, b = b, a % b
    return a

# Diffie-Hellman Key Exchange Implementation
def diffie_hellman(p, g):
    print(f"Publicly Shared Prime (p): {p}")
    print(f"Publicly Shared Primitive Root (g): {g}")

    # Private keys (chosen randomly)
    a = random.randint(2, p - 2)
    b = random.randint(2, p - 2)
    print(f"\nAlice's Private Key (a): {a}")
    print(f"Bob's Private Key (b): {b}")

    # Public keys
    A = pow(g, a, p)
    B = pow(g, b, p)
    print(f"\nAlice's Public Key (A = g^a mod p): {A}")
    print(f"Bob's Public Key (B = g^b mod p): {B}")

 # Shared secret key computation
    key_Alice = pow(B, a, p)
    key_Bob = pow(A, b, p)

    print(f"\nShared Secret (computed by Alice): {key_Alice}")
    print(f"Shared Secret (computed by Bob): {key_Bob}")

    if key_Alice == key_Bob:
        print("\n✅ Both keys match! Secure communication established.")
    else:
        print("\n❌ Keys do not match. Something went wrong.")

# Example demonstration
p = 23 # A small prime number
g = 5  # Primitive root modulo 23

diffie_hellman(p, g)