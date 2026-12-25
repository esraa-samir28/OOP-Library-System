package OOPAssignment;

//A child of LibraryItem which stores the issue number

public class Magazine extends LibraryItem{
    private int issueNumber;

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }



    public Magazine(String title, int issueNumber){
        super(title);

       this.issueNumber = issueNumber;
    }


    @Override
    public int getLoanPeriodDays() {
        return 7;
    }

    @Override
    public String getType() {
        return "Magazine";
    }

}
