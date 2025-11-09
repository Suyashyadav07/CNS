import java.security.MessageDigest;
import java.util.Scanner;

public class SHA1Example {

    // Function to calculate SHA-1 hash
    public static String calculateSHA1(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] messageDigest = md.digest(text.getBytes());

            // Convert byte array to hex string
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text to hash: ");
        String text = sc.nextLine();

        // Compute original SHA-1 digest
        String digest = calculateSHA1(text);
        System.out.println("\nOriginal Text: " + text);
        System.out.println("SHA-1 Message Digest: " + digest);

        // Demonstrate avalanche effect
        String modifiedText = text + "!";
        String modifiedDigest = calculateSHA1(modifiedText);

        System.out.println("\nAfter modifying the input slightly:");
        System.out.println("Modified Text: " + modifiedText);
        System.out.println("SHA-1 Message Digest: " + modifiedDigest);

        sc.close();
    }
}
