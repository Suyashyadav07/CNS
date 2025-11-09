import java.util.Random;

public class DiffieHellman {

    // Function to compute (base^exp) % mod using fast modular exponentiation
    public static long modPow(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;
        while (exp > 0) {
            if ((exp & 1) == 1)
                result = (result * base) % mod;
            exp >>= 1;
            base = (base * base) % mod;
        }
        return result;
    }

    public static void diffieHellman(long p, long g) {

        System.out.println("Publicly Shared Prime (p): " + p);
        System.out.println("Publicly Shared Primitive Root (g): " + g);

        Random random = new Random();

        // Private keys
        long a = 2 + random.nextInt((int)p - 3);
        long b = 2 + random.nextInt((int)p - 3);

        System.out.println("\nAlice's Private Key (a): " + a);
        System.out.println("Bob's Private Key (b): " + b);

        // Public keys
        long A = modPow(g, a, p);
        long B = modPow(g, b, p);

        System.out.println("\nAlice's Public Key (A = g^a mod p): " + A);
        System.out.println("Bob's Public Key (B = g^b mod p): " + B);

        // Shared secret keys
        long keyAlice = modPow(B, a, p);
        long keyBob = modPow(A, b, p);

        System.out.println("\nShared Secret (computed by Alice): " + keyAlice);
        System.out.println("Shared Secret (computed by Bob): " + keyBob);

        if (keyAlice == keyBob)
            System.out.println("\n✅ Both keys match! Secure communication established.");
        else
            System.out.println("\n❌ Keys do not match. Something went wrong.");
    }

    public static void main(String[] args) {
        long p = 23; // prime
        long g = 5;  // primitive root

        diffieHellman(p, g);
    }
}
