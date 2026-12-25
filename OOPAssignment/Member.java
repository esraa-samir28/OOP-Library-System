package OOPAssignment;

//Represents a person who borrows items from the library and stores their information and borrowed items

import java.util.ArrayList;
import java.util.List;

public class Member{
   private String memberId;
   private String name;
   private int maxAllowed;

   private List<LibraryItem> borrowedItems;


    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public void setMaxAllowed(int maxAllowed) {
        this.maxAllowed = maxAllowed;
    }


    public Member(String memberId, String name, int maxAllowed) {

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (maxAllowed <= 0) {
            throw new IllegalArgumentException("Maximum must be positive");
        }

        this.memberId = memberId;
        this. name = name;
        this.maxAllowed = maxAllowed;

        borrowedItems = new ArrayList<>();  // every new member starts with zero borrowed items
        }


//method tells how many items the member currently has as size() that counts the elements inside the list
    public int getBorrowedCount(){
        return borrowedItems.size();
        }

    public boolean canBorrowMore(){
        if(borrowedItems.size() < maxAllowed){
          return true;
            }
         return false;
        }


//helper two methods to add and remove items from the member's list
    public void addBorrowedItems(LibraryItem item){
            borrowedItems.add(item);
        }

    public void removeBorrowedItems(LibraryItem item){
            borrowedItems.remove(item);
        }

}
