import com.examly.model.Book;

public class MainApp {
    public static void main(String[] args) {

        System.out.println("Welcome to Library Management System");

        Book b1 = new Book("City Library", 8, "John");
        b1.checkBookStock();

        Book b2 = new Book("Central Library", 15, "Jane");
        b2.checkBookStock();
    }
}