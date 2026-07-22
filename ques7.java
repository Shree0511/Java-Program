import java.util.Scanner;

class ques7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age < 5) {
            System.out.println("Category: Free Entry");
            System.out.println("Amount = ₹0");
        } else if (age <= 18) {
            System.out.println("Category: Child Ticket");
            System.out.println("Amount = ₹100");
        } else {
            System.out.println("Category: Adult Ticket");
            System.out.println("Amount = ₹200");
        }
    }
}