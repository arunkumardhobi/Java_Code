import java.util.Scanner;
//Create a program that uses an enum to represent days of the week and determine if the given day is a weekend.
enum days {
    Sunday,
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday,
}

public class Week5_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day (Sunday,Monday,Tuesday,Friday,Saturday):");
        days day = days.valueOf(sc.nextLine());
        try {
            if (day.equals(days.Sunday) | day.equals(days.Saturday)) {
                System.out.println("today is holiday");

            } else {
                System.out.println("today is not holiday");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
