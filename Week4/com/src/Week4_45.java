//Extract Words: Write a regex to extract all words from a string (words are separated by spaces).
public class Week4_45 {
    public static void main(String[] args) {
        String[] Words =Common1_10.getStringFromUser().split("\s");
        Common1_10.displayArray(Words);
    }
}
