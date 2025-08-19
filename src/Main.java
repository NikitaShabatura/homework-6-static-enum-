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
        System.out.println(Basket.getAverageBasketPrice());
    }
}