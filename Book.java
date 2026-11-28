
class Book {
    String title;
    String author;
    double price;

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void displayDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        Book b1 = new Book("Java Programming", "James Gosling", 500);
        Book b2 = new Book("Python Basics", "Guido van Rossum", 400);

        b1.displayDetails();

        System.out.println("------------------");

        b2.displayDetails();
    }
}

