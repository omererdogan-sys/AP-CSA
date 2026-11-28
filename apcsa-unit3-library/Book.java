public class Book{
    private String title="Unknown";
    private String author="Unknown";
    private boolean borrowed= false;
    private int timesBorrowed=0;
    private static int bookCount=0;
    
    public Book(String title, String author){ //Main book creator
        this.title=title; //setting the variable title to the input title
        this.author=author; //setting the variable author to the input author
        bookCount++;
    }
    public Book(String title){ //Secondary book
        this(title,"Unknown");//Refer back to main booker
    }
    public Book(){ //secondary book
        this("Unknown","Unknown"); //refer back to main booker
    }
    public String getTitle(){ //Get the title of the given book
        return this.title;
    }
    public String getAuthor(){ //Get the author of the given book
        return this.author;
    }
    public boolean isBorrowed(){ //Check if that book is borrowed (Borrowed variable)
        return borrowed;
    }
    public int getTimesBorrowed(){ //Times its borrowed (updated via borrow)
        return timesBorrowed;
    }
    public void setAuthor(String author){ //changes the author
        this.author=author;
    }
    public boolean borrow(){ //Borrows a book
        if (borrowed==true){
            return false;
        }
        else{
            timesBorrowed++;
            borrowed=false;
            return true;
        }
    }
    public void giveBack(){ //returns the borrowed book
        if (borrowed==true){
            borrowed=false;
        }
    }
    public boolean sameAuthor(Book other){ //compares author of 2 book objects
        if (this.author==other.author){
            return true;
        }
        else{
            return false;
        }
    }
    public Book morePopular(Book other){ //Return the book that has higher borrow count.
        if (this.timesBorrowed>=other.timesBorrowed){
            return this;
        }
        else{
            return other;
        }
    }
    public static int getBookCount(){
        return bookCount;
    }
    public String toString(){
        return (title+" by "+author+" ["+borrowed+"]");
    }
}
