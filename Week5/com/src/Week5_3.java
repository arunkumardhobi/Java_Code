//Write a program that takes a list of numbers with possible duplicates and returns a
// list of unique numbers using a HashSet. Also, demonstrate how to convert a Set back to a List.
public class Week5_3 {
    public static void main(String[] args) {
        Common obj = new Common();
       Common.display(obj.convertHasetToArraylist(obj.uniqueArraylist(Common.getArrayListFromUser())));
    }
}
