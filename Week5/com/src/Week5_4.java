//Implement a method to reverse a List
// without using the Collections.reverse() method. Use loops or recursion to achieve this.
public class Week5_4 {
    public static void main(String[] args) {
        Common obj = new Common();
        Common.display(obj.reverseArrayList(Common.getArrayListFromUser()));
    }
}
