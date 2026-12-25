package OOPAssignment;

//A child of LibraryItem which stores the author's name and number of pages

public class Book extends LibraryItem{
   private String author;
   private int pages;


    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }



    public Book(String title, String author, int pages){
    super(title);

    this.author = author;
    this.pages = pages;
    }


    @Override
    public int getLoanPeriodDays() {
        return 21;
    }


    @Override
    public String getType() {
        return "Book";
    }

}
