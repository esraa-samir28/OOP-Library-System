package OOPAssignment;

//parent class which contains the information shared by all library items

public abstract class LibraryItem {

    private String id;   //Unique item ID
    private String title;  //Item name
    private boolean borrowed;   //Is it borrowed?
    private static int totalItemsCreated = 0;


/*
totalItemsCreated > Counts all created items
IDs nextNumber > Generates unique
 */
    protected static int nextNumber = 1;


    public static int getTotalItemsCreated() {
        return totalItemsCreated;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


/*
The constructor takes the title, checks that it's not null or empty and generates the id automatically using the
static counter and increases numbers and the total items created by one
*/
    public LibraryItem(String title){
    if (title == null || title.isEmpty()){
        throw new IllegalArgumentException("Title can't be empty");
    }
    this.title = title;
    this.id = "ITEM-" + nextNumber;
    this.borrowed = false;

    nextNumber++;
    totalItemsCreated++;
}


    public void markBorrowed() {
        this.borrowed = true;
    }

    public void markReturned() {
        this.borrowed = false;
    }


//concrete methods (shared by all items)
    public void displayInfo() {
        System.out.println(
                getId() + " | " + getTitle()
                + " | " + getType()
                + " | loan: " + getLoanPeriodDays() + " days"
                + " | " + (isBorrowed() ? "OUT" : "available"));
    }


    public abstract int getLoanPeriodDays();

    public abstract String getType();

}
