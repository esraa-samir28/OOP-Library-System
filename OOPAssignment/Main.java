package OOPAssignment;

//This is where the program starts as it displays the menu and takes input from the user
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library();
        int choice = 0;

        while (choice != 7) {
            System.out.println("===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
                continue;   // go back to the menu
            }

            switch (choice) {
                case 1:
                    // Add item
                    System.out.println("Choose item type: ");
                    System.out.println("1- Book");
                    System.out.println("2- Magazine");
                    System.out.println("3- DVD");
                    int type = Integer.parseInt(input.nextLine());
                    System.out.println("Enter title: ");
                    String title = input.nextLine();

                    if (type == 1) {

                        System.out.print("Enter author: ");
                        String author = input.nextLine();

                        System.out.print("Enter pages: ");
                        int pages = Integer.parseInt(input.nextLine());
                        library.addItem(new Book(title, author, pages));

                    } else if (type == 2) {
                        System.out.print("Enter issue number: ");
                        int issue = Integer.parseInt(input.nextLine());
                        library.addItem(new Magazine(title, issue));
                    } else if (type == 3) {
                        System.out.print("Enter runtime minute: ");
                        int runtime = Integer.parseInt(input.nextLine());
                        library.addItem(new DVD(title, runtime));
                    } else {
                        System.out.println("Invalid item type");
                    }
                    System.out.println("Item added successfully.");
                    break;

                case 2:
                    // Add member
                    System.out.println("Enter member ID: ");
                    String ID = input.nextLine();
                    System.out.println("Enter member name: ");
                    String name = input.nextLine();
                    System.out.println("Enter member max allowed items: ");
                    int maxNumber = Integer.parseInt(input.nextLine());
                    Member member = new Member(ID, name, maxNumber);
                    library.addMember(member);
                    System.out.println("Member added successfully.");
                    break;

                case 3:
                    // Borrow item
                    System.out.println("Enter member ID: ");
                    String memberID = input.nextLine();
                    System.out.println("Enter item ID: ");
                    String itemID = input.nextLine();
                    try {
                        library.borrowItem(memberID, itemID);
                        System.out.println("Item borrowed successfully.");
                    } catch (LibraryException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    // Return item
                    System.out.println("Enter member ID: ");
                    String returnMemberID = input.nextLine();
                    System.out.println("Enter item ID: ");
                    String returnItemID = input.nextLine();
                    try {
                        library.returnItem(returnMemberID, returnItemID);
                        System.out.println("Item returned successfully.");
                    } catch (LibraryException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 5:
                    library.listCatalog();
                    break;

                case 6:
                    library.printReport();
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}