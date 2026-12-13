
import java.util.ArrayList;

public class QuietZoneDevice {

    private NoiseSensor sensor;
    private ArrayList<Integer> history;

    // Constructor
    public QuietZoneDevice(NoiseSensor sensor) {
        this.sensor = sensor;
        this.history = new ArrayList<>();
    }

    public void displayStatus() {

        int reading = sensor.getNoiseValue();

        NoiseLevel level = new NoiseLevel(reading);

        history.add(reading);

        System.out.println("Noise Reading: " + reading);
        System.out.println("Noise Status: "
                + level.determineLevel());
        System.out.println("LED: "
                + level.determineLED());
    }

    public void displayHistory() {

        System.out.println("\n--- NOISE HISTORY ---");

        if (history.isEmpty()) {
            System.out.println("No readings recorded yet.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.println(
                        "Reading " + (i + 1) + ": "
                                + history.get(i));
            }
        }
    }
    

    // Display summary report
    public void displaySummary() {

        int quietCount = 0;
        int moderateCount = 0;
        int loudCount = 0;
        int total = 0;

        for (int reading : history) {

            total += reading;

            if (reading < 35) {
                quietCount++;
            }
            else if (reading < 70) {
                moderateCount++;
            }
            else {
                loudCount++;
            }
        }

        System.out.println("\n--- NOISE SUMMARY REPORT ---");

        System.out.println("Total Readings: "
                + history.size());

        System.out.println("Quiet Readings: "
                + quietCount);

        System.out.println("Moderate Readings: "
                + moderateCount);

        System.out.println("Loud Readings: "
                + loudCount);

        if (!history.isEmpty()) {

            double average = (double) total
                    / history.size();

            System.out.printf(
                    "Average Noise Reading: %.2f%n",
                    average);
        }
        else {
            System.out.println(
                    "No readings available for average.");
        }
    }
}
