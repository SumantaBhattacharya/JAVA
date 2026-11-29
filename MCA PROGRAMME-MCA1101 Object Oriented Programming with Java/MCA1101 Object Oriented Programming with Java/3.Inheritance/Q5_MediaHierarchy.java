/* 5. Consider an example of book shop which sells books & video tapes. It’s modeled by Book & 
Tape classes. These two classes are inherited from the abstract class called Media. The Media 
class has common data members such as title & publication. The Book class has data 
member for storing a no. of pages in a book & Tape class has the playing time in a tape. Each 
class will have method such as read ( ) & show ( ). Write a program that models this class  
hierarchy & processes objects using reference to base class only. */

// These two classes are inherited from the abstract class called Media.
abstract class Media{//An abstract class is a class you can't create objects from.
    // The Media class has common data members such as title & publication.
    String title, publication;

    public Media(String title, String publication){
        this.title = title;
        this.publication = publication;
    }

    // Each class will have method such as read ( ) & show ( ).

    // An abstract class is allowed to have no abstract methods
    /*An abstract method has:
    No body
    Only declaration*/

    // only abstract methods must be overridden by subclasses.
    abstract void read();
    abstract void show();

}

// Book class is inherited from the abstract class called Media.
class Book extends Media {
    // The Book class has data member for storing a no. of pages in a book
    int no_ofPages;

    public Book(int no_ofPages, String title, String publication) {
        super(title, publication);
        this.no_ofPages = no_ofPages;
    }

    public void read() {
        System.out.println("Book Title: " + title);
    }

    public void show() {
        System.out.println("Book Title: " + title);
        System.out.println("Book Publication: " + publication);
        System.out.println("Book Number of Pages: " + no_ofPages);
    }

}

// Tape class is inherited from the abstract class called Media.
// Tape class has the playing time in a tape.
class Tape extends Media{
    double playingTime;

    public Tape(double playingTime, String title, String publication) {
        super(title, publication);
        this.playingTime = playingTime;
    }

    public void read() {
        System.out.println("Tape Title: " + title);
    }

    public void show() {
        System.out.println("Tape Title: " + title);
        System.out.println("Tape Publication: " + publication);
        System.out.println("Tape Playing time: " + playingTime);
    }

}

public class Q5_MediaHierarchy {
    public static void main(String[] args) {
        // processes objects using reference to base class only
        Media media = new Book(440, "Java 2 Fifth Edition", "Tata McGraw-Hill");

        media.read();
        media.show();

        Media tape = new Tape(143, "SOFTWARE ENGINEERING", "S. CHAND");

        tape.read();
        tape.show();
    }
}
