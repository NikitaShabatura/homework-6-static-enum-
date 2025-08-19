public class Computer {
    private final String vendor;
    private final String name;
    private CPU cpu;
    private RAM ram;
    private InformationStorageDevice informationStorageDevice;
    private Screen screen;
    private Keyboard keyboard;


    public Computer(String vendor, String name) {
        this.vendor = vendor;
        this.name = name;
    }

    public String getVendor() {
        return vendor;
    }

    public String getName() {
        return name;
    }

    public RAM getRam() {
        return ram;
    }

    public CPU getProcessor() {
        return cpu;
    }

    public InformationStorageDevice getInformationStorageDevice() {
        return informationStorageDevice;
    }

    public Screen getScreen() {
        return screen;
    }

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public void setProcessor(CPU cpu) {
        this.cpu = cpu;
    }

    public void setRam(RAM ram) {
        this.ram = ram;
    }

    public void setInformationStorageDevice(InformationStorageDevice informationStorageDevice) {
        this.informationStorageDevice = informationStorageDevice;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public void setKeyboard(Keyboard keyboard) {
        this.keyboard = keyboard;
    }

    public int totalWeight() {
        return cpu.getWeight() + ram.getWeight() + informationStorageDevice.getWeight() + screen.getWeight() + keyboard.getWeight();
    }

    @Override
    public String toString() {
        return "Производитель компьютера: " + vendor + "\n" +
                "Название компьютера: " + name + "\n" +
                cpu + "\n" +
                ram + "\n" +
                informationStorageDevice + "\n" +
                screen + "\n" +
                keyboard;
    }
}
