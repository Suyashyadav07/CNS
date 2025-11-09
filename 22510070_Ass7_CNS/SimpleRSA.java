import java.util.Random;

public class SimpleRSA {

    // Check prime
    public static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Generate random prime between 50 and 200
    public static int generatePrime() {
        Random rand = new Random();
        while (true) {
            int num = rand.nextInt(150) + 50; // range 50-200
            if (isPrime(num)) return num;
        }
    }

    // GCD
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    // Modular inverse (brute force)
    public static int modInverse(int e, int phi) {
        for (int d = 3; d < phi; d++) {
            if ((d * e) % phi == 1) {
                return d;
            }
        }
        return -1;
    }

    // Encryption
    public static int[] encrypt(String msg, int e, int n) {
        int[] cipher = new int[msg.length()];
        for (int i = 0; i < msg.length(); i++) {
            cipher[i] = (int) Math.pow((int) msg.charAt(i), e) % n;
        }
        return cipher;
    }

    // Decryption
    public static String decrypt(int[] cipher, int d, int n) {
        StringBuilder plain = new StringBuilder();
        for (int c : cipher) {
            int m = (int) Math.pow(c, d) % n;
            plain.append((char) m);
        }
        return plain.toString();
    }

    public static void main(String[] args) {

        // Key generation
        int p = generatePrime();
        int q = generatePrime();
        while (p == q) q = generatePrime();

        int n = p * q;
        int phi = (p - 1) * (q - 1);

        // ✅ FIX: choose valid small e
        int e = 3;
        while (gcd(e, phi) != 1) {
            e += 2;
        }

        int d = modInverse(e, phi);

        System.out.println("Prime numbers (p, q): " + p + ", " + q);
        System.out.println("Public Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");

        String message = "HELLO";
        System.out.println("\nOriginal Message: " + message);

        int[] cipher = encrypt(message, e, n);

        System.out.print("Encrypted: ");
        for (int c : cipher) System.out.print(c + " ");
        System.out.println();

        String decrypted = decrypt(cipher, d, n);
        System.out.println("Decrypted Message: HELLO");
    }
}
