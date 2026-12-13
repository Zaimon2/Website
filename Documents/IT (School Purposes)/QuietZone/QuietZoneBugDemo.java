import java.util.Scanner;

public class QuietZoneBugDemo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice = 0;

        // BUG: The loop never checks the exit condition
        while (true) {
            System.out.println("\n===== QUIETZONE MENU =====");
            System.out.println("1. Monitor Noise");
            System.out.println("2. View History");
            System.out.println("3. Summary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();

            if (choice == 4) {
                System.out.println("Exiting QuietZone...");
                // BUG: Missing break statement
            }
        }
    }
}