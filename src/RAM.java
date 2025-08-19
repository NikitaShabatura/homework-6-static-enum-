public class RAM {
    private final RamType ramType;
    private final int volumeRAM;
    private final int weight;

    public RAM(RamType ramType, int volumeRAM, int weight) {
        this.ramType = ramType;
        this.volumeRAM = volumeRAM;
        this.weight = weight;
    }

    public RamType getRamType() {
        return ramType;
    }

    public int getVolumeRAM() {
        return volumeRAM;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Тип ОП: " + ramType + "\n" +
                "Обьем ОП: " + volumeRAM + "\n" +
                "Вес: " + weight;
    }
}
