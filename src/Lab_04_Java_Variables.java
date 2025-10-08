public class Lab_04_Java_Variables {
    public static void main(String[] args) {
        // ----- Part 1: int vars -----
        int intOperandA = 13;
        int intOperandB = 5;
        int intSum = intOperandA + intOperandB;
        int intProduct = intOperandA * intOperandB;
        int intDifference = intOperandA - intOperandB;
        int intQuotient = intOperandA / intOperandB;   // integer division (truncates)
        int intModulo = intOperandA % intOperandB;     // remainder

        System.out.println("INTS:");
        System.out.println("The sum using ints of " + intOperandA + " and " + intOperandB + " is " + intSum);
        System.out.println("The product using ints of " + intOperandA + " and " + intOperandB + " is " + intProduct);
        System.out.println("The difference using ints of " + intOperandA + " and " + intOperandB + " is " + intDifference);
        System.out.println("The quotient using ints of " + intOperandA + " and " + intOperandB + " is " + intQuotient);
        System.out.println("The modulo using ints of " + intOperandA + " and " + intOperandB + " is " + intModulo);

        // ----- Part 1: double vars -----
        double doubleOperandA = 13.0;
        double doubleOperandB = 5.0;
        double doubleSum = doubleOperandA + doubleOperandB;
        double doubleProduct = doubleOperandA * doubleOperandB;
        double doubleDifference = doubleOperandA - doubleOperandB;
        double doubleQuotient = doubleOperandA / doubleOperandB;

        System.out.println();
        System.out.println("DOUBLES:");
        System.out.println("The sum using doubles of " + doubleOperandA + " and " + doubleOperandB + " is " + doubleSum);
        System.out.println("The product using doubles of " + doubleOperandA + " and " + doubleOperandB + " is " + doubleProduct);
        System.out.println("The difference using doubles of " + doubleOperandA + " and " + doubleOperandB + " is " + doubleDifference);
        System.out.println("The quotient using doubles of " + doubleOperandA + " and " + doubleOperandB + " is " + doubleQuotient);

        // ----- Surprise check -----
        System.out.println();
        System.out.println("Notice how int division truncates: " + intOperandA + " / " + intOperandB + " = " + intQuotient +
                " but with doubles it's " + doubleQuotient);

        // ----- Your own variables (examples) -----
        double myLunchCost = 12.50;
        int numberOfSiblings = 2;
        boolean isItRaining = false;
        double gasPricePerGallon = 3.89;
        int favoriteNumber = 23;
        double shoeSize = 9.5;
        int birthMonth = 7; // July
        String fullName = "Your Name Here";

        System.out.println();
        System.out.println("The cost of my lunch is: " + myLunchCost);
        System.out.println("Number of siblings: " + numberOfSiblings);
        System.out.println("Is it raining? " + isItRaining);
        System.out.println("Gas price per gallon: $" + gasPricePerGallon);
        System.out.println("My favorite number: " + favoriteNumber);
        System.out.println("My shoe size: " + shoeSize);
        System.out.println("My birth month (1-12): " + birthMonth);
        System.out.println("My full name: " + fullName);
    }
}