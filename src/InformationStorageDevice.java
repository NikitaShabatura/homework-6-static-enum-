public class InformationStorageDevice {
    private final InformationStorageDeviceType informationStorageDeviceType;
    private final int volume;
    private final int weight;

    public InformationStorageDevice(InformationStorageDeviceType informationStorageDeviceType, int volume, int weight) {
        this.informationStorageDeviceType = informationStorageDeviceType;
        this.volume = volume;
        this.weight = weight;
    }

    public InformationStorageDeviceType getInformationStorageDeviceType() {
        return informationStorageDeviceType;
    }

    public int getVolume() {
        return volume;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Тип накопителя информации: " + informationStorageDeviceType + "\n" +
                "Обьем накопителя информации: " + volume + "\n" +
                "Вес: " + weight;
    }
}
