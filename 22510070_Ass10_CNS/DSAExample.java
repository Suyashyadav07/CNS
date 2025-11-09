import java.security.*;
import java.util.Scanner;

public class DSAExample {

    public static void main(String[] args) {
        try {
            // Step 1: Key Generation
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("DSA");
            keyGen.initialize(2048);  // key size
            KeyPair keyPair = keyGen.generateKeyPair();
            PrivateKey privateKey = keyPair.getPrivate();
            PublicKey publicKey = keyPair.getPublic();

            System.out.println("Private and Public Keys generated successfully!\n");

            // Step 2: Accept a message
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a message to sign: ");
            String message = sc.nextLine();
            byte[] messageBytes = message.getBytes();

            // Step 3: Sign the message
            Signature signatureObj = Signature.getInstance("SHA256withDSA");
            signatureObj.initSign(privateKey);
            signatureObj.update(messageBytes);
            byte[] signature = signatureObj.sign();

            System.out.println("\nDigital Signature (hex): " + bytesToHex(signature));

            // Step 4: Verify the signature
            Signature verifyObj = Signature.getInstance("SHA256withDSA");
            verifyObj.initVerify(publicKey);
            verifyObj.update(messageBytes);

            if (verifyObj.verify(signature)) {
                System.out.println("\nSignature verification successful - Message is authentic and unaltered.");
            } else {
                System.out.println("\nSignature verification failed - Invalid signature.");
            }

            // Step 5: Demonstrate security by altering the message
            System.out.println("\nAttempting to verify with altered message...");
            byte[] tamperedMessage = (message + "!").getBytes();

            Signature verifyTampered = Signature.getInstance("SHA256withDSA");
            verifyTampered.initVerify(publicKey);
            verifyTampered.update(tamperedMessage);

            if (verifyTampered.verify(signature)) {
                System.out.println("\nVerification successful (unexpected).");
            } else {
                System.out.println("\nVerification failed for altered message - Integrity maintained.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Helper: Convert bytes to hex
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
