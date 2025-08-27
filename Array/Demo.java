class Book {
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // toString method to print object info
    // public String toString() {
    //     return "Title: " + title + ", Author: " + author;
    // }
}

public class Demo {
    public static void main(String args[]) {
        Book[] books = new Book[3];

        books[0] = new Book("book1", "author1");
        books[1] = new Book("book2", "author2");
        books[2] = new Book("book3", "author3");

        // print them
        for (Book b : books) {
            System.out.println(b.title);
        }
    }
}
