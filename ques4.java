import java.util.Scanner;

class ques4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter experience in years: ");
        int exp = sc.nextInt();

        double bonus;

        if (exp > 5) {
            bonus = salary * 0.20;
        } else {
            bonus = salary * 0.10;
        }

        double finalSalary = salary + bonus;

        System.out.println("Bonus = ₹" + bonus);
        System.out.println("Final Salary = ₹" + finalSalary);
    }
}