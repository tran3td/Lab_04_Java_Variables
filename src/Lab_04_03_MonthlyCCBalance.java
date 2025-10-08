import java.text.NumberFormat;

public class Lab_04_03_MonthlyCCBalance {
    public static void main(String[] args) {
        double startingBalance = 5000.00;
        double annualRate = 0.17;              // 17% APR
        double monthlyRate = annualRate / 12;  // monthly periodic rate

        // Month 1
        double interestMonth1 = startingBalance * monthlyRate;
        double balanceAfterMonth1 = startingBalance + interestMonth1;

        // Month 2 (interest on new balance, no payment made)
        double interestMonth2 = balanceAfterMonth1 * monthlyRate;
        double balanceAfterMonth2 = balanceAfterMonth1 + interestMonth2;

        NumberFormat money = NumberFormat.getCurrencyInstance();
        System.out.println("Starting balance: " + money.format(startingBalance));
        System.out.println("APR: " + (annualRate * 100) + "% (" + (monthlyRate * 100) + "% monthly)");
        System.out.println("Interest due after 1 month: " + money.format(interestMonth1));
        System.out.println("Balance after 1 month: " + money.format(balanceAfterMonth1));
        System.out.println("Interest due after 2 months: " + money.format(interestMonth2));
        System.out.println("Balance after 2 months: " + money.format(balanceAfterMonth2));
    }
}