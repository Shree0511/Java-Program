import java.util.Scanner;

class ques1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int t = sc.nextInt();

        double amount = p * Math.pow((1 + r / 100), t);

        System.out.println("Final Amount = " + amount);
    }
}