# Digital Signature Algorithm (DSA) using the cryptography library
from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.asymmetric import dsa
from cryptography.exceptions import InvalidSignature

# Step 1: Key Generation
private_key = dsa.generate_private_key(key_size=2048)
public_key = private_key.public_key()
print("Private and Public Keys generated successfully!\n")

# Step 2: Accept a message
message = input("Enter a message to sign: ").encode()

# Step 3: Sign the message
signature = private_key.sign(
    message,
    hashes.SHA256()
)
print("\nDigital Signature (r,s):", signature.hex())

# Step 4: Verify the signature
try:
    public_key.verify(signature, message, hashes.SHA256())
    print("\nSignature verification successful - Message is authentic and unaltered.")
except InvalidSignature:
    print("\nSignature verification failed - Message or signature is invalid.")

# Step 5: Demonstrate security by altering the message
tampered_message = message + b"!"
print("\nAttempting to verify the signature with an altered message...")
try:
    public_key.verify(signature, tampered_message, hashes.SHA256())
    print("\nVerification successful (unexpected).")
except InvalidSignature:
    print("\nVerification failed for altered message - Integrity maintained.")
