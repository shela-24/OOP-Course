class Book {

    String title;
    String author;

    // Constructor 1: Only title
    Book(String title) {
        this.title = title;
    }

    // Constructor 2: Both title and author
    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Display book information
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    public static void main(String[] args) {

        // Creating book with only title
        Book b1 = new Book("Java Programming");

        // Creating book with both title and author
        Book b2 = new Book("C Programming", "Dennis Ritchie");

        b1.display();
        b2.display();
    }
}