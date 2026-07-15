public class Computer {

    public double calculatePrice(double basePrice) {
        return basePrice;
    }

    public double calculatePrice(double basePrice, double tax) {
        double total = basePrice + tax;
        return total;
    }

    public double calculatePrice(double basePrice, double tax, double discount) {
        double total = basePrice + tax - discount;
        return total;
    }
}
