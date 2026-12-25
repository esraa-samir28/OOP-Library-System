package OOPAssignment;
/*
This class is the main manager of the system which stores all items and members and handles borrowing and returning
It knows which items exist, which members are registered and which items are currently borrowed
It also controls borrowing and returning
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library{
   private Map<String, LibraryItem> catalog = new HashMap<>();             //stores the item ID and the actual item
   private Map<String, Member> members = new HashMap<>();                  //stores the member ID and the actual member
   private Set<String> borrowedIds = new HashSet<>();                      //stores the IDs of items currently borrowed

//this method adds an item to the catalog
    public void addItem(LibraryItem item){
        catalog.put(item.getId(), item);
        System.out.println("Stored item IDs: " + catalog.keySet());
    }


//this method registers a member
    public void addMember(Member m) {
        members.put(m.getMemberId(), m);
    }


    public void borrowItem(String memberId, String itemId)
            throws LibraryException {
        System.out.println("Stored item IDs: " + catalog.keySet());
        Member member = members.get(memberId);

        if (member == null) {
            throw new LibraryException("Member does not exist");
        }

        LibraryItem item = catalog.get(itemId);
        if (item == null) {
            throw new LibraryException("Item does not exist");

        }

        if (item.isBorrowed()) {
            throw new LibraryException("Item is already borrowed");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("Member reached borrowing limit");

        }

        item.setBorrowed(true);                //Changes borrowed status to true
        member.addBorrowedItems(item);    //Adds item to member's list
        borrowedIds.add(itemId);         //Adds ID to borrowed IDs set

        System.out.println("Borrowed " + itemId + " to " + memberId);
    }


    public void returnItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);

        if (member == null) {
            throw new LibraryException("Member does not exist");
        }

        LibraryItem item = catalog.get(itemId);

        if (item == null) {
            throw new LibraryException("Item does not exist");
        }

        if (!item.isBorrowed() || !borrowedIds.contains(itemId)) {
            throw new LibraryException("Item is not borrowed");
        }

        if (member.getBorrowedCount() == 0) {
            throw new LibraryException("Member did not borrow this item");
        }

        item.setBorrowed(false);
        member.removeBorrowedItems(item);
        borrowedIds.remove(itemId);

        System.out.println("Returned " + itemId);
    }


    private boolean borrowed = false;   // new items start as not borrowed

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }


//this method displays every item
    public void listCatalog() {
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();

            if (item.isBorrowed()) {
                System.out.println("Status: Borrowed");
            } else {
                System.out.println("Status: Available");
            }
        }
    }

//this method prints a report with total items, borrowed items and IDs
    public void printReport() {
        System.out.println("---------- REPORT ----------");
        System.out.println("Total items: " + catalog.size());
        System.out.println("Currently out: " + borrowedIds.size());
        System.out.println("Borrowed IDs: " + borrowedIds);

        int books = 0;
        int magazines = 0;
        int dvds = 0;
        for (LibraryItem item : catalog.values()) {

            if (item.getType().equals("Book")) {
                books++;
            }
            else if (item.getType().equals("Magazine")) {
                magazines++;
            }
            else if (item.getType().equals("DVD")) {
                dvds++;
            }
        }
        System.out.println("Items by type: "
                + "{Book=" + books
                + ", Magazine=" + magazines
                + ", DVD=" + dvds + "}");

        System.out.println("Total created: "
                + LibraryItem.getTotalItemsCreated());

        System.out.println("----------------------------");
    }

}
