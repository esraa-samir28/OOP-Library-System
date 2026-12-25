package OOPAssignment;

//A child of LibraryItem which stores the runtime in minutes

public class DVD extends LibraryItem{
    int runtimeMinutes;

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int runtimeMinutes) {
        this.runtimeMinutes = runtimeMinutes;
    }


    public DVD(String title, int runtimeMinutes){
        super(title);

        this.runtimeMinutes = runtimeMinutes;
    }



    @Override
    public int getLoanPeriodDays() {
        return 3;
    }

    @Override
    public String getType() {
        return "DVD";
    }


}
