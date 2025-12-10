import java.util.Scanner;
//Write an enum to represent various traffic light signals and their durations.
enum signalLight {
    Red,
    Green,
    Yellow
}

public class Week5_12 {
    public static void main(String[] args) {
        System.out.println("Enter the input(Red,Green,Yellow):");
        Scanner sc = new Scanner(System.in);
        signalLight light = signalLight.valueOf(sc.next());
        try {
            switch (light) {
                case Red:
                    System.out.println("Please stop the car");
                    break;
                case Green:
                    System.out.println("you can Drive the car");
                    break;
                case Yellow:
                    System.out.println("Stop the car yellow");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
