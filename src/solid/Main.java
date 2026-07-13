
package solid;

interface Book {
    void gotBookDetails();
}

class TextBook implements Book {
    public void gotBookDetails() {
        System.out.println("TextBooks issued.");
    }
}

class Novel implements Book {
    public void gotBookDetails() {
        System.out.println("Novels issued.");
    }
}

class Libary {
    Book book;
    
    Libary(Book book) {
        this.book = book;
    }

    public void issueBook() {
        book.gotBookDetails();
    }
}

public class Main {
    public static void main(String[] args) {
        Libary L1= new Libary(new TextBook());
        L1.issueBook();

        Libary L2= new Libary(new Novel());
        L2.issueBook();
    }
}