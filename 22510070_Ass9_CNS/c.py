import hashlib
# Function to calculate SHA-1 hash
def calculate_sha1(text):
    # Encode the text into bytes
    encoded_text = text.encode()
    # Compute SHA-1 digest
    sha1_hash = hashlib.sha1(encoded_text)
    # Return hexadecimal representation
    return sha1_hash.hexdigest()
# Input from user
text = input("Enter text to hash: ")
# Compute hash
digest = calculate_sha1(text)
print(f"\nOriginal Text: {text}")
print(f"SHA-1 Message Digest: {digest}")
# Demonstrate avalanche effect
modified_text = text + "!"
modified_digest = calculate_sha1(modified_text)
print("\nAfter modifying the input slightly:")
print(f"Modified Text: {modified_text}")
print(f"SHA-1 Message Digest: {modified_digest}")
