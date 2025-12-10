import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Pattern;

public class Common30_50 {

    public static String getInputFromUser() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter the string:");
            return sc.nextLine();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public String reverseStringByStack(String input) {
        String reverse = "";
        try {
            Stack<Character> stack = new Stack<Character>();
            for (char c : input.toCharArray()) {
                stack.push(c);
            }
            while (!stack.isEmpty()) {
                reverse = reverse + stack.pop();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return reverse;
    }

    public void printPermutn(String str, String ans) {
        for (int i = 0; i < str.length(); i++) {
            if (str.length() == 0) {
                System.out.println(ans);
                return;
            }
            char ch = str.charAt(i);
            String ros = str.substring(0, i) +
                    str.substring(i + 1);
            printPermutn(ros, ans + ch);
        }
    }

    public int countSubstring(String input, String substring) {
        int count = 0;
        int index = 0;
        try {
            while ((index = input.indexOf(substring, index)) != -1) {
                count++;
                index = index + substring.length();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

    public void checkBalancedBrackets(String input) {
        try {
            Stack<Character> stack = new Stack<>();
            for (char ch : input.toCharArray()) {
                if (ch == '{' || ch == '[' || ch == '(') {
                    stack.push(ch);
                } else if (ch == '}' || ch == ']' || ch == ')') {
                    if (!stack.isEmpty()) {
                        char temp = stack.pop();
                    }
                }
            }
            if (stack.isEmpty()) {
                System.out.println("balanced brackets");
            } else {
                System.out.println("unbalanced brackets");
                while (!stack.isEmpty()) {
                    System.out.println("Print the element that is in the stack:" + stack.pop());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void checkDigits(String input) {
        try {
            if (input.matches("[0-9]+")) {
                System.out.println("String is only contain the digits");
            } else {
                System.out.println("this is string");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean emailValidetion(String email) {
        Pattern pattern = null;
        try {
            String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
            pattern = Pattern.compile(regex);
            return pattern.matcher(email).matches();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public String extractDigits(String input) {
        try {
            return input.replaceAll("[^0-9]", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return input;
    }

    public String replaceDigits(String input) {
        try {
            return input.replaceAll("[0-9]+", "#");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "";
    }

    public boolean checkIpv4(String ip) {
        String regex = "(([0-9]|[1-9][0-9]|1[0-9][0-9]|2[0-4][0-9]|25[0-5])\\.){3}([0-9]|[1-9][0-9]|1[0-9][0-9]|2[0-4][0-9]|25[0-5])";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(ip).matches();
    }

    public boolean validateUserName(String username) {
        try {
            Pattern pattern = Pattern.compile("[a-zA-Z]{5,10}");
            return pattern.matcher(username).matches();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean validateDate(String date) {
        try {
            Pattern pattern = Pattern.compile("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$");
            return pattern.matcher(date).matches();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean validetePhoneNumber(String phoneNumber) {
        try {
            return (Pattern.matches("^[6-9][0-9]{9}$", phoneNumber));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public  String removeHtmlTags(String str) {
        try {
            return str.replaceAll("<.*?>", "");
        }catch(Exception e) {
            e.printStackTrace();
        }

        return str;
    }
}
