import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Читаем первую строку, сохраняя пробелы
        if (!scanner.hasNextLine()) {
            printErrors(true, true, true, false);
            return;
        }
        String password = scanner.nextLine();

        boolean lenError = password.length() < 8 || password.length() > 16;
        boolean upperError = password.chars().noneMatch(Character::isUpperCase);
        boolean digitError = password.chars().noneMatch(Character::isDigit);
        boolean charError = !password.matches("[a-zA-Z0-9]+");

        if (!lenError && !upperError && !digitError && !charError) {
            System.out.println("OK");
        } else {
            printErrors(lenError, upperError, digitError, charError);
        }
        scanner.close();
    }

    private static void printErrors(boolean len, boolean upper, boolean digit, boolean charErr) {
        if (len) System.out.println("LEN");
        if (upper) System.out.println("UPPER");
        if (digit) System.out.println("DIGIT");
        if (charErr) System.out.println("CHAR");
    }
}