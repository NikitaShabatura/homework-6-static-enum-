public class CPU {
    private final double frequencyProcessor;
    private final int numberOfCores;
    private final String manufacturer;
    private final int weight;

    public CPU(double frequencyProcessor, int numberOfCores, String manufacturer, int weight) {
        this.frequencyProcessor = frequencyProcessor;
        this.numberOfCores = numberOfCores;
        this.manufacturer = manufacturer;
        this.weight = weight;
    }

    public double getFrequencyProcessor() {
        return frequencyProcessor;
    }

    public int getNumberOfCores() {
        return numberOfCores;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Частота процессора: " + frequencyProcessor + "\n" +
                "Количество ядер: " + numberOfCores + "\n" +
                "Производитель: " + manufacturer +  "\n" +
                "Вес: " + weight;
    }
}
