public class Screen {
    private final double diagonal;
    private final ScreenType screenType;
    private final int weight;

    public Screen(double diagonal, ScreenType screenType, int weight) {
        this.diagonal = diagonal;
        this.screenType = screenType;
        this.weight = weight;
    }

    public double getDiagonal() {
        return diagonal;
    }

    public ScreenType getScreenType() {
        return screenType;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Диагональ: " + diagonal + "\n" +
                "Тип матрицы: " + screenType + "\n" +
                "Вес: " + weight;
    }
}
