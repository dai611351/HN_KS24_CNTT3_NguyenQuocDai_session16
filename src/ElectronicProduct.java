public class ElectronicProduct extends Product {

    private int warrantyMonths;
    private static final double WARRANTY_FEE = 1_000_000;

    public ElectronicProduct(String id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }
    @Override
    public double calculateFinalPrice() {
        if (warrantyMonths > 12) {
            return price + WARRANTY_FEE;
        }
        return price;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Warranty: " + warrantyMonths + " months");
    }
}