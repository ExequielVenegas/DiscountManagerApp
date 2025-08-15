
public class Main {
    public static void main(String[] args) {

        DiscountManager dm = DiscountManager.getInstance();

        // Aplicar un descuento de ejemplo
        double precioOriginal = 50000;
        double precioConDescuento = dm.applyDiscount(precioOriginal, 20);

        System.out.println("Precio original: $" + precioOriginal);
        System.out.println("Precio con 20% de descuento: $" + precioConDescuento);
        
    }
}
