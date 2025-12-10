// String Comparison: Compare two strings lexicographically (using compareTo())
public class Week4_10 {
    public static void main(String[] args) {
        int result = Common1_10.getStringFromUser().compareTo(Common1_10.getStringFromUser());
        System.out.println("Comparison result: " + result);
        if (result == 0) {
            System.out.println("Both strings are equal.");
        } else if (result > 0) {
            System.out.println("First string is lexicographically greater than second.");
        } else {
            System.out.println("First string is lexicographically smaller than second.");
        }
    }
}
