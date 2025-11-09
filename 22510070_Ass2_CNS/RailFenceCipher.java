public class RailFenceCipher {

    public static String encrypt(String text, int key) 
    {
        StringBuilder[] rails = new StringBuilder[key];
        for (int i = 0; i < key; i++) {
            rails[i] = new StringBuilder();
        }

        int dir = 1; // direction: 1 = down, -1 = up
        int row = 0;

        for (char c : text.toCharArray()) 
        {
            rails[row].append(c);
            row += dir;
            if (row == key - 1) dir = -1;
            else if (row == 0) dir = 1;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder rail : rails) {
            result.append(rail);
        }

        return result.toString();
    }

    public static String decrypt(String cipher, int key) 
    {
        int n = cipher.length();
        int[] railLengths = new int[key];

        // Step 1: Count how many characters go in each rail
        int row = 0, dir = 1;
        for (int i = 0; i < n; i++) 
        {
            railLengths[row]++;
            row += dir;
            if (row == key - 1) dir = -1;
            else if (row == 0) dir = 1;
        }

        // Step 2: Split the cipher text into each rail
        String[] rails = new String[key];
        int start = 0;
        for (int i = 0; i < key; i++) {
            rails[i] = cipher.substring(start, start + railLengths[i]);
            start += railLengths[i];
        }

        // Step 3: Rebuild the original text by traversing rails zig-zag
        int[] railIndices = new int[key];
        char[] result = new char[n];
        row = 0;
        dir = 1;

        for (int i = 0; i < n; i++) 
        {
            result[i] = rails[row].charAt(railIndices[row]++);
            row += dir;
            if (row == key - 1) dir = -1;
            else if (row == 0) dir = 1;
        }

        return new String(result);
    }

    public static void main(String[] args) {
        String plaintext = "WEAREDISCOVEREDFLEEATONCE";
        int key = 3;

        String encrypted = encrypt(plaintext, key);
        System.out.println("Encrypted (Rail Fence): " + encrypted);

        String decrypted = decrypt(encrypted, key);
        System.out.println("Decrypted (Rail Fence): " + decrypted);
    }
}
