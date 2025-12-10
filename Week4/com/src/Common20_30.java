import java.util.Arrays;
import java.util.HashMap;

public class Common20_30 {
    public boolean checkSubstring(String input, String substring) {
        if (input.contains(substring)) {
            return true;
        }
        return false;
    }

    public boolean CheckUniqueString(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Character key : map.keySet()) {
            return map.get(key) == 1;
        }
        return false;
    }

    public String longestCommonPrefix(String[] arr) {
        Arrays.sort(arr);
        String first = arr[0];
        String last = arr[arr.length - 1];
        int minLength = Math.min(first.length(), last.length());
        int i = 0;
        while (i < minLength && first.charAt(i) == last.charAt(i)) {
            i++;
        }
        return first.substring(0, i);
    }

    public boolean checkSubsequence(String input, String subq) {
        return input.contains(subq);
    }

    public StringBuffer insertCharInString(String str, char ch, int index) {
        return new StringBuffer(str).insert(index, ch);
    }

    public String stringExpansion(String input) {
        StringBuilder s = new StringBuilder();
        Common1_10 common1_10 = new Common1_10();
        HashMap<Character, Integer> map = common1_10.frequencyCount(input);
        for (char key : map.keySet()) {
            s.append(key).append(map.get(key));
        }
        return s.toString();
    }

    public void reverseEachWords(String str) {
        String[] s = str.split("\s");
        for (String string : s) {
            StringBuilder builder = new StringBuilder(string);
            System.out.println(builder.reverse().toString());
        }
    }

    public String joinString(String a[]) {
        return String.join("-", a);
    }

    public int leargesLengthoftWord(String input) {
        String[] Words = input.split("\s");
        int leargestWord = Words[0].length();
        for (String s1 : Words)
            if (s1.length() > leargestWord) {
                leargestWord = s1.length();
            }
        return leargestWord;
    }

    public void removeAdjacentDuplicates(String input) {
        StringBuilder sb = new StringBuilder();
        int n = input.length();
        for (int i = 0; i < n; i++) {
            boolean flag = true;
            while (i + 1 < n && input.charAt(i) == input.charAt(i + 1)) {
                i++;
                flag = false;
            }
            if (flag) {
                sb.append(input.charAt(i));
            }
        }
        System.out.println("After remove Adjacent Duplicates:" + sb);
    }
    public void longestPalindromeSubstring(String input) {
        int len = input.length();
        String longestPalindromeSubstring="";
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                String sub = input.substring(i, j + 1);
                Common1_10 c1 = new Common1_10();
                if (c1.isPalindrome(sub)) {
                    if (sub.length() > longestPalindromeSubstring.length()) {
                        longestPalindromeSubstring = sub;
                    }
                }
            }
        }
        System.out.println(" longest Palindrome Substring:"+longestPalindromeSubstring);
    }
}
