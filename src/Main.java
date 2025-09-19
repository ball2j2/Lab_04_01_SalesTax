public class Main {
    public static void main(String[] args) {
        double purchasePrice = 55; //
        double salesTaxRate = 0.05;
        double salesTaxAmount = purchasePrice * salesTaxRate;

        System.out.println("Purchase price: $" + purchasePrice);
        System.out.println("Sales tax (5%): $" + salesTaxAmount);
    }
}
