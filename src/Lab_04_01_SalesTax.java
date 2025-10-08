import java.text.NumberFormat;

public class Lab_04_01_SalesTax {
    public static void main(String[] args) {
        double price = 79.99;         // item price
        double taxRate = 0.05;        // 5% sales tax
        double salesTax = price * taxRate;

        NumberFormat money = NumberFormat.getCurrencyInstance();
        System.out.println("Price: " + money.format(price));
        System.out.println("Sales tax (5%): " + money.format(salesTax));
        System.out.println("Total: " + money.format(price + salesTax));
    }
}