//Write a program to count the occurrences of each character
// in a string using a HashMap. Output the result in the format: Character: Count.
public class Week5_5 {
    public static void main(String[] args) {
        Common obj = new Common();
        Common.displayMap(obj.frequencyCount(Common.getStringFromUser()));
    }
}
