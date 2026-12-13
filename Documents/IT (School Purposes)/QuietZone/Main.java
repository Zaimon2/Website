import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        NoiseSensor sensor = new NoiseSensor(0);
        QuietZoneDevice device =
                new QuietZoneDevice(sensor);

        boolean running = true;

        System.out.println("==============================");
        System.out.println("       QUIETZONE SYSTEM");
        System.out.println("==============================");

        while (running) {

            System.out.println("\n[1] Monitor Noise Level");
            System.out.println("[2] View Noise History");
            System.out.println("[3] View Summary Report");
            System.out.println("[4] Exit");
            System.out.print("Choose an option: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input!");
                input.next();
                continue;
            }

            int choice = input.nextInt();

            if (choice == 1) {

                int reading;

                while (true) {

                    System.out.print(
                        "Enter noise reading (0-100): ");

                    if (input.hasNextInt()) {

                        reading = input.nextInt();

                        if (reading >= 0 && reading <= 100) {
                            break;
                        }

                        System.out.println(
                            "Enter a value from 0 to 100.");

                    } else {

                        System.out.println(
                            "Please enter a number.");

                        input.next();
                    }
                }

                sensor.setNoiseValue(reading);
                device.displayStatus();

            } else if (choice == 2) {

                device.displayHistory();

            } else if (choice == 3) {

                device.displaySummary();

            } else if (choice == 4) {

                running = false;

                System.out.println(
                    "QuietZone System shutting down...");

            } else {

                System.out.println(
                    "Invalid option! Choose 1, 2, 3 or 4.");
            }
        }

        input.close();
    }
}
