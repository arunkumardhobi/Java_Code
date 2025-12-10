import java.util.Scanner;

//Use an enum to represent different order statuses (Pending, Shipped, Delivered) in an order management system.
enum orderStatus {
    Pending,
    Shipping,
    Delivered
}

public class Week5_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the orders status(Pending, Shipped, Delivered): ");
        orderStatus input = orderStatus.valueOf(sc.nextLine());
        try {
            switch (input) {
                case Pending:
                    System.out.println("the order is Pending");
                    break;
                case Shipping:
                    System.out.println("the order is Shipping");
                    break;
                case Delivered:
                    System.out.println("the order is Delivered");
                    break;
                default:
                    System.out.println("Invalid input");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
