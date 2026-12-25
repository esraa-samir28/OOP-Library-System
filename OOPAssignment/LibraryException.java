package OOPAssignment;

//A special exception class that helps to display errors when someone breaks a library rule

public class LibraryException extends Exception{

//(message) sends the error message to the parent Exception class
    public LibraryException(String message){
        super(message);
    }
}
