
public class OOPS1 {

    public static void main(String args[]) {
        Book n1 = new Book();
        Library l1 = new Library();
        n1.bookprint();
        l1.boook();
    }
}

class Library {

    void boook() {
        System.out.println("Library");
    }
}

class Book {

    void bookprint() {
        System.out.println("Book loaded:");
    }
}
