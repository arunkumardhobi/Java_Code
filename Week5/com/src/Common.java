import java.util.*;

public class Common {
    public static String getStringFromUser() {
        Scanner sc = new Scanner(System.in);
        try {
            while (true) {
                System.out.print("Enter a string (letters only): ");
                String input = sc.nextLine();
                if (input.matches("[A-Za-z ]+")) {
                    return input;
                } else {
                    System.out.println("Invalid input. Only alphabetic characters are allowed.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static int getValueFromUser() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a number:");
            String input = sc.nextLine();

            if (input.matches("[0-9]+")) {
                return Integer.parseInt(input);
            } else {
                System.out.println("String is not allow please Enter the number");
            }
        }
    }

    public static void displayMap(LinkedHashMap<String, Integer> map) {
        try {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                System.out.println("Character: " + entry.getKey() + " -> Count: " + entry.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public LinkedHashMap<String, Integer> frequencyCountOfWords(String input) {
        try {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
            String[] words = input.split("\\s+");
            for (String word : words) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
            List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
            list.sort(Map.Entry.<String, Integer>comparingByValue().reversed());
            LinkedHashMap<String, Integer> result = new LinkedHashMap<>();
            for (Map.Entry<String, Integer> entry : list) {
                result.put(entry.getKey(), entry.getValue());
            }
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public HashMap<Character, Integer> frequencyCount(String s) {

        HashMap<Character, Integer> map = new HashMap<>();
        try {
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            return map;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static void displayMap(HashMap<Character, Integer> map) {
        try {
            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                System.out.println("Character: " + entry.getKey() + " -> Count: " + entry.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /// /library
    public static ArrayList<String> availableBooks = new ArrayList<>();
    public static ArrayList<String> borrowedBooks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public void addBook(String bookName) {
        try {
            availableBooks.add(bookName);
            System.out.println(" book is added to the availableBooks.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeBook(String bookName) {
        try {
            if (availableBooks.remove(bookName)) {
                System.out.println(bookName + "removed from available books.");
            } else if (borrowedBooks.remove(bookName)) {
                System.out.println(bookName + "removed from borrowed books.");
            } else {
                System.out.println(bookName + "not found in the system.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchBook(String bookName) {
        try {
            if (availableBooks.contains(bookName)) {
                System.out.println("Book is Available");
            } else if (borrowedBooks.contains(bookName)) {
                System.out.println("Book is Borrowed");
            } else {
                System.out.println("Book is not found in the system");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void checkAvailability(String bookName) {
        try {
            if (availableBooks.contains(bookName)) {
                System.out.println("Book is currently Available");
            } else if (borrowedBooks.contains(bookName)) {
                System.out.println("Book  Borrowed.");
            } else {
                System.out.println("Books not found in the library");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void borrowBook(String bookName) {
        try {
            if (availableBooks.contains(bookName)) {
                availableBooks.remove(bookName);
                borrowedBooks.add(bookName);
                System.out.println("Book is successfully borrowed");
            } else if (borrowedBooks.contains(bookName)) {
                System.out.println("Book is already borrowed");
            } else {
                System.out.println(" Book is not found in the library");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook(String bookName) {
        try {
            if (borrowedBooks.contains(bookName)) {
                borrowedBooks.remove(bookName);
                availableBooks.add(bookName);
                System.out.println("returning the book");
            } else if (availableBooks.contains(bookName)) {
                System.out.println("Error: Book was not marked as borrowed.");
            } else {
                System.out.println("Book is not recognized in the system.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void displayAllBooks() {
        try {
            if (availableBooks.isEmpty()) {
                System.out.println("No books currently available");
            } else {
                for (String s : availableBooks) {
                    System.out.println(s);
                }
            }
            if (borrowedBooks.isEmpty()) {
                System.out.println("No books currently borrowed.");
            } else {
                for (String s : borrowedBooks) {
                    System.out.println(s);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Integer> getArrayListFromUser() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int size;
        try {
            size = Common.getValueFromUser();

            for (int i = 0; i < size; i++) {
                System.out.print("Enter a number: ");
                String input = sc.nextLine();

                if (input.matches("[0-9]+")) {
                    list.add(Integer.parseInt(input));
                } else {
                    System.out.println(" String is not allow Enter the number");
                }
            }
            return list;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public HashSet<Integer> uniqueArraylist(ArrayList<Integer> list) {
        HashSet<Integer> set = new HashSet<>();
        try {
            for (int a : list) {
                set.add(a);
            }
            return set;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public ArrayList<Integer> convertHasetToArraylist(HashSet<Integer> set) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        try {
            for (int b : set) {
                list.add(b);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void display(ArrayList<Integer> list) {
        for (int c : list) {
            System.out.println("ArrayList Element:" + c);
        }
    }

    public ArrayList<Integer> reverseArrayList(ArrayList<Integer> list) {
        try {
            for (int i = 0; i < list.size() / 2; i++) {
                int temp = list.get(i);
                list.set(i, list.get(list.size() - i - 1));
                list.set(list.size() - i - 1, temp);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public <T> Object swap(T[] array, int index1, int index2) {
        try {
            if (index1 < 0 || index1 >= array.length || index2 < 0 || index2 >= array.length) {
                throw new IllegalArgumentException("Invalid indices");
            }
            T temp = array[index1];
            array[index1] = array[index2];
            array[index2] = temp;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    //Stack
    public static Stack<Object> stack = new Stack<>();

    public static void pushInStack(Object obj) {
        try {
            stack.push(obj);
            System.out.println("The element is pushed in stack");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void popFromStack() {
        try {
            if (!stack.isEmpty()) {
                stack.pop();
                System.out.println("The element is popped from stack");
            } else {
                System.out.println("The stack is empty");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Object getGenericValueFromUser() {
        try {
            System.out.println("Enter the value:");
            Scanner sc = new Scanner(System.in);
            return sc.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Object[] mergeLists(ArrayList<Object> list1, ArrayList<Object> list2) {
        ArrayList<Object> mergedList = new ArrayList<>();
        try {
            boolean flag = false;
            if (list1.get(0) instanceof String && list2.get(0) instanceof String) {
                flag = true;
            } else if (list1.get(0) instanceof Integer && list2.get(0) instanceof Integer) {
                flag = true;
            } else {
                flag = false;
            }
            if (flag) {
                mergedList.addAll(list1);
                mergedList.addAll(list2);
            } else {
                System.out.println("both list are not same type");
            }
            return mergedList.toArray();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void printList(Object[] obj) {
        try {
            for (Object o : obj) {
                System.out.println(o);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Object> getListfromUser() {
        ArrayList<Object> list = new ArrayList<>();
        try {
            System.out.println("Enter the size of the list:");
            Scanner sc = new Scanner(System.in);
            int size =Common.getValueFromUser();
            System.out.println("please enter the same type data in list:");
            for (int i = 0; i < size; i++) {
                System.out.println("Enter the list element");
                list.add(sc.next());
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}



