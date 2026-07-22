import java.util.Scanner;

class ques9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int seats = 5;

        while (seats > 0) {
            System.out.println("Available seats: " + seats);
            System.out.print("Book a seat? (yes/no): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("yes")) {
                seats--;
                System.out.println("Seat booked");
            } else {
                break;
            }
        }

        if (seats == 0) {
            System.out.println("Booking closed");
        }
    }
}