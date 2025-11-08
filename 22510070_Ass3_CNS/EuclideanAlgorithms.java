import java.util.Scanner;

public class EuclideanAlgorithms {

    // Function to compute GCD using Euclidean Algorithm
    public static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // Function to implement Extended Euclidean Algorithm
    // Returns array {gcd, x, y} such that ax + by = gcd
    public static int[] extendedGCD(int a, int b) {
        if (b == 0) {
            return new int[]{a, 1, 0}; // gcd = a, x = 1, y = 0
        }
        int[] vals = extendedGCD(b, a % b);
        int gcd = vals[0];
        int x1 = vals[1];
        int y1 = vals[2];
        int x = y1;
        int y = x1 - (a / b) * y1;
        return new int[]{gcd, x, y};
    }

    // Function to compute modular inverse of a modulo m
    public static int modInverse(int a, int m) {
        int[] vals = extendedGCD(a, m);
        int gcd = vals[0];
        int x = vals[1];
        if (gcd != 1) {
            return -1; // Modular inverse does not exist if a and m are not coprime
        } else {
            return (x % m + m) % m; // Ensure positive result
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Euclidean and Extended Euclidean Algorithm Implementation\n");

        System.out.print("Enter first integer (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second integer (b): ");
        int b = sc.nextInt();

        // Euclidean Algorithm
        int gcdVal = gcd(a, b);
        System.out.println("\nGCD of " + a + " and " + b + " is: " + gcdVal);

        // Extended Euclidean Algorithm
        int[] extGCD = extendedGCD(a, b);
        System.out.println("Bézout coefficients: x = " + extGCD[1] + ", y = " + extGCD[2]);
        System.out.println("Check: " + a + "*" + extGCD[1] + " + " + b + "*" + extGCD[2] + " = " + extGCD[0]);

        // Modular Inverse
        int modInv = modInverse(a, b);
        if (modInv == -1) {
            System.out.println("Modular inverse of " + a + " modulo " + b + " does not exist.");
        } else {
            System.out.println("Modular inverse of " + a + " modulo " + b + " is: " + modInv);
        }

        sc.close();
    }
}
