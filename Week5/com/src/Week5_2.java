//Implement a simple library management system where books can be added, removed, and searched using an ArrayList.
// The system should also allow checking the availability of a book and borrowing it.
public class Week5_2 {
    public static void main(String[] args) {
        Common obj = new Common();
        Common.availableBooks.add("Hc verma");
        Common.availableBooks.add("The psychology of money");
        Common.availableBooks.add("Maths 1");
        Common.borrowedBooks.add("Java program");
        int choice;
        do {
            System.out.println("1 Add Book");
            System.out.println("2 Remove Book");
            System.out.println("3 Search Book");
            System.out.println("4 Display All Books");
            System.out.println("5 Check Availability");
            System.out.println("6 Borrow Book");
            System.out.println("7 Return Book");
            System.out.println("0  Exit");
            System.out.print("Enter your choice: ");
            choice = Common.getValueFromUser();
            switch (choice) {
                case 1:
                    obj.addBook(Common.getStringFromUser());
                    break;
                case 2:
                    obj.removeBook(Common.getStringFromUser());
                    break;
                case 3:
                    obj.searchBook(Common.getStringFromUser());
                    break;
                case 4:
                    obj.displayAllBooks();
                    break;
                case 5:
                    Common.checkAvailability(Common.getStringFromUser());
                    break;
                case 6:
                    obj.borrowBook(Common.getStringFromUser());
                    break;
                case 7:
                    obj.returnBook(Common.getStringFromUser());
                    break;
                case 0:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid Input. Please enter a number from the(0-7).");
            }
        } while (choice != 0);
        Common.scanner.close();
    }
}
