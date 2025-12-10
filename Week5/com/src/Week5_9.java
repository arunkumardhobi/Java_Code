import java.util.Scanner;
//Implement an enum representing different user roles (Admin, User, Guest) and their associated permissions.
enum role {
    Admin,
    User,
    Guest
}
public class Week5_9 {
    public static void main(String[] args) {
        System.out.println("Please Enter the role (Admin,Guest,User)");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        try {
            if (input.equals(role.Admin.toString())) {
                System.out.println("This is Admin");
            } else if (input.equals(role.User.toString())) {
                System.out.println("This is User");

            }else if (input.equals(role.Guest.toString())) {
                System.out.println("This is Guest");
            }
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
