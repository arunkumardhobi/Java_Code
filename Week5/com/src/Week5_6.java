import java.util.Arrays;

//Implement a generic method swap() that takes an array and two indices, and swaps the elements at the given indices.
// Test this method with different data types such as Integer and String.
public class Week5_6 {
    //    public static Object[] getGenericArray() {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the length of the array: ");
//        int length = Integer.parseInt(sc.nextLine());
//        Object[] obj = new Object[length];
//        for (int i = 0; i < length; i++) {
//            System.out.println("Enter the value of " + i + ": ");
//            obj[i] = sc.nextLine();
//        }
//        return obj;
//    }
    public static void main(String[] args) {
        Common obj = new Common();
        Integer[] intArray = {1, 2, 3, 4, 5};
        System.out.println("After swap:" + Arrays.toString(intArray));
        System.out.println("Before swap: " + Arrays.toString(intArray));
        obj.swap(intArray, 0, 4);
        System.out.println("After swap: " + Arrays.toString(intArray));
        String[] stringArray = {"Java", "python", "C++"};
        System.out.println("Before swap:" + Arrays.toString(stringArray));
        obj.swap(stringArray, 0, 2);
        System.out.println("After swap: " + Arrays.toString(stringArray));
    }
}


