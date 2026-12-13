public class NoiseSensor {

    private int noiseValue;

    public NoiseSensor(int noiseValue) {
        this.noiseValue = noiseValue;
    }

    public int getNoiseValue() {
        return noiseValue;
    }

    public void setNoiseValue(int noiseValue) {
        if (noiseValue >= 0 && noiseValue <= 100) {
            this.noiseValue = noiseValue;
        } else {
            System.out.println("Must be between 0 and 100.");
        }
    }
}