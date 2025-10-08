import java.text.NumberFormat;

public class Lab_04_02_YearlyMaintenanceCost {
    public static void main(String[] args) {
        double spring = 120.00;
        double summer = 200.00;
        double fall = 150.00;
        double winter = 175.00;

        double total = spring + summer + fall + winter;

        NumberFormat money = NumberFormat.getCurrencyInstance();
        System.out.println("Spring: " + money.format(spring));
        System.out.println("Summer: " + money.format(summer));
        System.out.println("Fall:   " + money.format(fall));
        System.out.println("Winter: " + money.format(winter));
        System.out.println("--------------------------");
        System.out.println("Total yearly maintenance: " + money.format(total));
    }
}