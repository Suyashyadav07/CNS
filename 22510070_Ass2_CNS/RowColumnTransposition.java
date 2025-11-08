
import java.util.Arrays;

public class RowColumnTransposition {

    public static String encrypt(String text, int[] key) {
        int cols = key.length;
        int rows = (int) Math.ceil((double) text.length() / cols);

        char[][] matrix = new char[rows][cols];
        int index = 0;

        // Fill the matrix row-wise
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (index < text.length()) {
                    matrix[r][c] = text.charAt(index++);
                } else {
                    matrix[r][c] = 'X'; // Padding character
                }
            }
        }

        StringBuilder result = new StringBuilder();

        // Read columns in the order of key
        for (int k = 0; k < cols; k++) {
            int col = key[k] - 1; // Assuming key is 1-based indexing
            for (int r = 0; r < rows; r++) {
                result.append(matrix[r][col]);
            }
        }
        return result.toString();
    }

    public static String decrypt(String cipher, int[] key) {
        int cols = key.length;
        int rows = (int) Math.ceil((double) cipher.length() / cols);

        char[][] matrix = new char[rows][cols];
        int index = 0;

        // Fill columns based on key order
        for (int k = 0; k < cols; k++) {
            int col = key[k] - 1;
            for (int r = 0; r < rows; r++) {
                if (index < cipher.length()) {
                    matrix[r][col] = cipher.charAt(index++);
                } else {
                    matrix[r][col] = 'X';
                }
            }
        }

        StringBuilder result = new StringBuilder();

        // Read row-wise to get original text
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                result.append(matrix[r][c]);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String plaintext = "WEAREDISCOVEREDFLEEATONCE";
        int[] key = {3, 1, 4, 2, 5}; // Column permutation key

        String encrypted = encrypt(plaintext, key);
        System.out.println("Encrypted (Row-Column): " + encrypted);

        String decrypted = decrypt(encrypted, key);
        System.out.println("Decrypted (Row-Column): " + decrypted);
    }
}
