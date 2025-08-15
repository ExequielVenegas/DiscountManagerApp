public class DiscountManager {

    private static final DiscountManager instance = new DiscountManager();

    private DiscountManager() {
    }

    public static DiscountManager getInstance() {
        return instance;
    }

    public double applyDiscount(double price, double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100.");
        }
        return price - (price * (percentage / 100));
    }
}
