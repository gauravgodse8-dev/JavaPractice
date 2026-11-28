
class Rectangle {
    double length;
    double breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    double calculateArea() {
        return length * breadth;
    }

    double calculatePerimeter() {
        return 2 * (length + breadth);
    }

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(10, 5);
        Rectangle r2 = new Rectangle(8, 4);

        System.out.println("Rectangle 1");
        System.out.println("Area: " + r1.calculateArea());
        System.out.println("Perimeter: " + r1.calculatePerimeter());

        System.out.println("--------------------");

        System.out.println("Rectangle 2");
        System.out.println("Area: " + r2.calculateArea());
        System.out.println("Perimeter: " + r2.calculatePerimeter());
    }
}

