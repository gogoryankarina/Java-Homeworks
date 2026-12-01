package system_desing;

public class Main1 {

    public static void main(String[] args) {

        Book b1 = new Book("Harry Potter", "J.K. Rowling", 20);
        Book b2 = new Book("The Hobbit", "Tolkien", 15);
        Book b3 = new Book("1984", "George Orwell", 18);
        Book b4 = new Book("Hamlet", "Shakespeare", 12);
        Book b5 = new Book("The Alchemist", "Paulo Coelho", 14);

        Library library1 = new Library("Central Library");
        Library library2 = new Library("Kargo Library");

        library1.addBook(b1);
        library1.addBook(b2);
        library1.addBook(b3);

        library2.addBook(b3);
        library2.addBook(b4);
        library2.addBook(b5);

        library1.showBooks();

        System.out.println();

        library2.showBooks();
    }
}
