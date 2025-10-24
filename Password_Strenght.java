import java.util.Scanner;

public class Password_Strenght {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();
        checkPassword(password);
    }

    public static void checkPassword(String password) {
        if (password.length() < 6) {
            System.out.println("Too Short");
        } else if (password.length() <= 10) {
            if (password.matches("[a-zA-Z]+") || password.matches("[0-9]+")) {
                System.out.println("Weak");
            } else if (password.matches(".*[a-zA-Z].*") && password.matches(".*[0-9].*")) {
                System.out.println("Medium");
            }
        } else {
            if (password.matches(".*[a-zA-Z].*") && password.matches(".*[0-9].*") && password.matches(".*[!@#$%^&*].*")) {
                System.out.println("Strong");
            }
        }
    }
}
