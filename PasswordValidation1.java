import java.util.Scanner;
import java.util.Random;

public class PasswordValidation1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter desired password length (6 to 20): ");
        int length = scanner.nextInt();

        if (length < 6 || length > 20) {
            System.out.println("Please choose a number between 6 and 20.");
            scanner.close();
            return;
        }

        String password = generatePassword(length);
        System.out.println("Here is your password: " + password);
        scanner.close();
    }

    private static String generatePassword(int length) {
        Random random = new Random();
        String validChars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(validChars.length());
            password.append(validChars.charAt(index));
        }

        return password.toString();
    }
}
