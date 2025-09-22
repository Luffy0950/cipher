import java.util.Scanner;

public class CaesarCipher {
    public static String encrypt (String text, int key){
        StringBuilder result = new StringBuilder();
        for (char ch :text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                char c = (char) (( ch - 'A' + key) % 26 + 'A');
                result.append(c);
            } else if (Character.isLowerCase(ch)) {
                char c = (char) ((ch- 'a'+ key) % 26 + 'a');
                result.append(c);
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    public static String decrypt (String cipher, int key){
        return encrypt(cipher, 26 -(key % 26));

}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String repeat;
        do {
            System.out.print("Enter text: ");
            String text = scanner.nextLine();
            System.out.print("Enter key (integer Shift): ");
            int key = scanner.nextInt();
            scanner.nextLine();

            String encryptedText = encrypt(text, key);
            System.out.println("Encrypted Text: " + encryptedText);

            String decryptedText = decrypt(encryptedText, key);
            System.out.println("Decrypted Text: " + decryptedText);

            System.out.print("\nDo you want to enter new text? (y/n): ");
            repeat = scanner.nextLine();

        } while (repeat.equalsIgnoreCase("y"));

        System.out.println("babye!");
        scanner.close();
    }
}
