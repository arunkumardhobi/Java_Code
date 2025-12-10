//Develop a generic method that merges two lists of the same type into a single list.
public class Week5_8 {
    public static void main(String[] args) {
        Common obj = new Common();
        Common.printList(obj.mergeLists(Common.getListfromUser(), Common.getListfromUser()));
    }
}
