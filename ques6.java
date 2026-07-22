import java.util.Scanner;

class ques6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String correctPassword = "admin123";

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (password.equals(correctPassword)) {
                System.out.println("Login successful");
                return;
            } else {
                System.out.println("Wrong password");
            }
        }

        System.out.println("Account locked");
    }
}