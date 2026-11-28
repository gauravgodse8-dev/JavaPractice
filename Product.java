
class Product {
    String name;
    double price;

    Product() {
        name = "Unknown";
        price = 0;
    }

    Product(String n) {
        name = n;
        price = 0;
    }

    Product(String n, double p) {
        name = n;
        price = p;
    }

    void displayDetails() {
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
        System.out.println("------------------");
    }

    public static void main(String[] args) {

        Product p1 = new Product();

        Product p2 = new Product("Laptop");

        Product p3 = new Product("Mobile", 25000);

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
    }
}
