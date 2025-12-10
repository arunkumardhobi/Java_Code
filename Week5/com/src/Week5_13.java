import java.util.Scanner;

// Enum for currency with conversion rate to INR
enum Currency {
    USD(98),
    EUR(103),
    GBP(116),
    INR(1);

    double rateToINR;
    Currency(double rateToINR) {
        this.rateToINR = rateToINR;
    }
}

public class Week5_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        double money = sc.nextDouble();
        sc.nextLine();
        System.out.print("From (USD, EUR, GBP, INR): ");
        String from = sc.nextLine();

        System.out.print("To (USD, EUR, GBP, INR): ");
        String to = sc.nextLine();
        try {
            Currency fromCurr = Currency.valueOf(from);
            Currency toCurr = Currency.valueOf(to);

            double inINR = money * fromCurr.rateToINR;
            System.out.println(inINR);
            double converted = inINR / toCurr.rateToINR;
            System.out.println("Converted Amount: " + converted + " " + to);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid currency entered.");
        }
    }
}
