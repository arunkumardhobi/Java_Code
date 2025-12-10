import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Common1_10 {

    public static String getStringFromUser() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a string (letters only): ");
            String input = sc.nextLine();

            // Allow only A–Z and a–z
            if (input.matches("[A-Za-z ]+")) {
                return input;
            } else {
                System.out.println("Invalid input. Only alphabetic characters are allowed.");
            }
        }
    }
    public static int getValueFromUser() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a number: ");
            String input = sc.nextLine();

            if (input.matches("[0-9]+")) {
                return Integer.parseInt(input);
            } else {
                System.out.println("Enter the number");
            }
        }
    }
 public static char getCharFromUser() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a character: ");
            String input = sc.nextLine();
            if (input.matches("[A-Za-z ]+")) {
                return input.charAt(0);
            }
            System.out.println("Invalid input. Only alphabetic characters are allowed.");
        }
 }
    public  static String [] getArrayfromUser(){
        System.out.println("Enter the array length:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n<=0){

            System.out.println("Enter the positive length");
        }
        System.out.println("Enter the array elements in the string format: ");

        String[] a = new String[n];
        for(int i=0;i<n;i++){
            a[i] = sc.next();
        }
        return a;
    }

    //Reverse a String
public String reverseString(String input) {

    return new StringBuffer(input).reverse().toString();
}
   // Palindrome Check
   public boolean isPalindrome(String input) {

return input.contentEquals(new StringBuilder(input).reverse());
   }
    //String Concatenation
    public String concatenation(String input1, String input2) {
        return input1 + input2;
    }

    //String to Uppercase: Convert all characters in a string to uppercase.
    public String convertUppercase(String input) {

        return input.toUpperCase();

    }
    //String to Lowercase: Convert all characters in a string to lowercase.
    public String convertlowercase(String input) {

        return input.toLowerCase();

    }
    //Substring Extraction: Extract a substring from a given string using the substring() method.
    public String subString(String input, int start, int end) {

        if (input == null) {
            return "Give me valid length";
        }

        int len = input.length();

        // Validate indexes
        if (start < 0 || end < 0 || start > end || end > len) {
            return "Give me valid length";
        }

        return input.substring(start, end);
    }

// Remove all whitespace characters
public String removeWhitespace(String input) {
    if (input == null) {
        return null;
    }
    String s = input.replaceAll("\\s+", "");
    return s;
}
public static void displayArray(String[] input) {
    for (String s : input) {
        System.out.println(s);
    }
}
   // Split a String: Split a string into an array of words based on spaces
    public String [] split(String input) {

        return  input.split("\\s+");
    }
    //remove Duplicates
    public  String removeDuplicates(String input) {
        StringBuilder result = new StringBuilder();
        boolean seen[] = new boolean[256]; // ASCII characters

        for (char c : input.toCharArray()) {
            if (!seen[c]) {
                seen[c] = true;
                result.append(c);
            }
        }
        return result.toString();
    }
    //Count Words: Count the number of words in a string.
    public int countWords(String str) {
        Common1_10 c = new Common1_10();

      return   c.split(str).length;
    }
    //Reverse Each Word: Reverse each word in a sentence while keeping the word order intact.
    public String [] reverseEachWords(String str) {
        Common1_10 c = new Common1_10();

        return c.reverseArray(c.split(str));
    }
//reverse the array of string
    public String[] reverseArray(String[] s) {
        for (int i = 0; i < s.length / 2; i++) {
            String temp = s[i];
            s[i] = s[s.length - 1 - i];
            s[s.length - 1 - i] = temp;
        }
        return s;
    }
//Character Frequency Count
    public HashMap<Character, Integer> frequencyCount(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        return map;
    }
    //Display the map
    public static  void displayMap(HashMap<Character, Integer> map) {
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println("Character: " + entry.getKey() + " -> Count: " + entry.getValue());
        }
    }

    public  void uniqueChar(String string) {
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for(char c : string.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map.toString());
        for (Character key : map.keySet()) {
            if(map.get(key) == 1) {
                System.out.println(key + " : " + map.get(key));
            }
        }
    }
    public  boolean checkAnagram(String s1, String s2) {
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
    public  String removeChars(String s1, char a) {
        return s1.replaceAll(Character.toString(a), "");
    }

    public void countVowelsConsonants(String input) {
        int Vowels = 0;
        int consonants = 0;
        for (char c : input.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o') {
                Vowels++;
            } else {
                consonants++;
            }
        }
        System.out.println("Vowels: " + Vowels+ " Consonants: " + consonants);
    }
    public void matchSubString(String input, String start, String end) {
        System.out.println("String is contain substring in start:" + input.startsWith(start) + " String is contain substring in end:" + input.endsWith(end));
    }

}

