public class Shape {
    void describe() {
        System.out.println("I am a shape.");
    }
}

class Circle extends Shape {
    void drawCircle() {
        System.out.println("Drawing a circle.");
    }
}

class Rectangle extends Shape {
    void drawSquare() {
        System.out.println("Drawing a square.");
    }
}
