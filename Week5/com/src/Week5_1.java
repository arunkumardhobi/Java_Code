//Create a program that reads a paragraph of text and uses a HashMap to count the frequency of each word.
// Display the word and its count in descending order of frequency.
public class Week5_1 {
    public static void main(String[] args) {
        Common obj = new Common();
        Common.displayMap( obj.frequencyCountOfWords(Common.getStringFromUser()));
    }
}