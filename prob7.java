import java.util.Scanner;

class prob7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of subject 1: ");
        int s1 = sc.nextInt();

        System.out.print("Enter marks of subject 2: ");
        int s2 = sc.nextInt();

        System.out.print("Enter marks of subject 3: ");
        int s3 = sc.nextInt();

        double average = (s1 + s2 + s3) / 3.0;

        if (s1 >= 35 && s2 >= 35 && s3 >= 35 && average >= 50) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }
    }
}