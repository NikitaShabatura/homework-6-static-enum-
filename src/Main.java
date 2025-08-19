public class Main {
    public static void main(String[] args) {
        Basket basket1 = new Basket();
        basket1.add("мясо", 100, 2);
        basket1.add("яйца", 70, 3);
        System.out.println("Общая стоимость товаров: " + basket1.getTotalPrice());

        Basket basket2 = new Basket();
        basket2.add("лимонад", 65,4);
        basket2.add("шоколад", 45,4);
        System.out.println("Общая стоимость товаров: " + basket2.getTotalPrice());

        System.out.println(Basket.getAveragePrice());
        System.out.println(Basket.getAverageBasketPrice() + System.lineSeparator());


        Computer computer1 = new Computer("Intel", "PC");
        computer1.setProcessor(new CPU(2.4, 8, "Intel", 200));
        computer1.setRam(new RAM(RamType.DDR4, 12000, 250));
        computer1.setInformationStorageDevice(new InformationStorageDevice(InformationStorageDeviceType.SSD, 512, 150));
        computer1.setScreen(new Screen(24.7, ScreenType.IPS, 4500));
        computer1.setKeyboard(new Keyboard(KeyboardType.GAME, true, 500));

        System.out.println(computer1);
        System.out.println("Общий вес комплектующих компьютера: " + computer1.totalWeight() + " г.");
    }
}