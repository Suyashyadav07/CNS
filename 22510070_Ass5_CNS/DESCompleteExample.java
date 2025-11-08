import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Scanner;

public class DESCompleteExample {

    // Convert a hex string to a byte array
    public static byte[] hexStringToByteArray(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
                                 + Character.digit(s.charAt(i+1), 16));
        }
        return data;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            // 1. Take plaintext input
            System.out.print("Enter plaintext: ");
            String plaintext = sc.nextLine();

            // 2. Take DES key input
            System.out.println("Enter 8-character ASCII key or 16-digit HEX key:");
            String keyInput = sc.nextLine();
            byte[] keyBytes;

            if (keyInput.length() == 8) {
                // ASCII key
                keyBytes = keyInput.getBytes();
            } else if (keyInput.length() == 16) {
                // Hexadecimal key
                keyBytes = hexStringToByteArray(keyInput);
            } else {
                System.out.println("Invalid key length! Use 8 ASCII chars or 16 hex digits.");
                return;
            }

            SecretKey key = new SecretKeySpec(keyBytes, "DES");

            // 3. Encrypt plaintext
            Cipher encryptCipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            encryptCipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] cipherBytes = encryptCipher.doFinal(plaintext.getBytes());
            String ciphertext = Base64.getEncoder().encodeToString(cipherBytes);

            // 4. Output ciphertext
            System.out.println("Encrypted Text (Ciphertext): " + ciphertext);

            // 5. Decrypt ciphertext
            Cipher decryptCipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            decryptCipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decryptedBytes = decryptCipher.doFinal(Base64.getDecoder().decode(ciphertext));
            String decryptedText = new String(decryptedBytes);

            System.out.println("Decrypted Text: " + decryptedText);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
