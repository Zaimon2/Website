public class NoiseLevel {

    private int noiseValue;

    public NoiseLevel(int noiseValue) {
        this.noiseValue = noiseValue;
    }

    public String determineLevel() {

        if (noiseValue < 35) {
            return "QUIET - Hilom";
        }
        else if (noiseValue < 70) {
            return "MODERATE - Tama tama ra";
        }
        else {
            return "LOUD - Saba na";
        }
    }

    public String determineLED() {

        if (noiseValue < 35) {
            return "GREEN";
        }
        else if (noiseValue < 70) {
            return "YELLOW";
        }
        else {
            return "RED";
        }
    }
}
