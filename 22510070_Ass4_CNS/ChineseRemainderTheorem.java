import java.util.Scanner;

public class ChineseRemainderTheorem {

    // Function to compute GCD using Euclidean Algorithm
    public static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // Extended Euclidean Algorithm to find modular inverse
    public static int modInverse(int a, int m) {
        int m0 = m, t, q;
        int x0 = 0, x1 = 1;

        if (m == 1) return 0;

        while (a > 1) {
            q = a / m;
            t = m;

            // m is remainder now
            m = a % m;
            a = t;

            t = x0;
            x0 = x1 - q * x0;
            x1 = t;
        }

        if (x1 < 0) x1 += m0;

        return x1;
    }

    // Function to implement CRT
    public static int crt(int[] a, int[] n) {
        int k = a.length;
        int N = 1;

        // Step 1: Compute product of all moduli
        for (int i = 0; i < k; i++) {
            N *= n[i];
        }

        int result = 0;

        // Step 2: Apply CRT formula
        for (int i = 0; i < k; i++) {
            int Ni = N / n[i];
            int Mi = modInverse(Ni, n[i]);
            result += a[i] * Ni * Mi;
        }

        return result % N; // Smallest non-negative solution
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Chinese Remainder Theorem (CRT) Implementation\n");

        System.out.print("Enter number of congruences: ");
        int k = sc.nextInt();

        int[] a = new int[k];
        int[] n = new int[k];

        System.out.println("Enter remainders (a[i]) and moduli (n[i]):");
        for (int i = 0; i < k; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
            System.out.print("n[" + i + "] = ");
            n[i] = sc.nextInt();
        }

        int x = crt(a, n);
        System.out.println("\nThe smallest non-negative solution x is: " + x);

        sc.close();
    }
}
