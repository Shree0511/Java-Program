import java.util.Scanner;

class prob6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();

        System.out.print("Do you have active loan? (true/false): ");
        boolean activeLoan = sc.nextBoolean();

        if (age >= 21 && salary >= 30000 && !activeLoan) {
            System.out.println("Eligible for loan");
        } else {
            System.out.println("Not eligible for loan");
        }
    }
}