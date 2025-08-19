public class Keyboard {
    private final KeyboardType keyboardType;
    private final boolean isBacklight;
    private final int weight;

    public Keyboard(KeyboardType keyboardType, boolean isBacklight, int weight) {
        this.keyboardType = keyboardType;
        this.isBacklight = isBacklight;
        this.weight = weight;
    }

    public KeyboardType getKeyboardType() {
        return keyboardType;
    }

    public boolean isBacklight() {
        return isBacklight;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Тип клавиатуры: " + keyboardType + "\n" +
                "Наличие подсветки: " + isBacklight + "\n" +
                "Вес: " + weight;
    }
}
