public class Task6 {

    public static void main(String[] args) {

        Shape circle = new Circle();
        Shape square = new Square();
        Shape triangle = new Triangle();
        Shape rectangle = new Rectangle();

        circle.draw();
        square.draw();
        triangle.draw();
        rectangle.draw();
    }
}
interface Shape {
    void draw();
}

class Circle implements Shape {

    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square implements Shape {

    public void draw() {
        System.out.println("Drawing Square");
    }
}

class Triangle implements Shape {

    public void draw() {
        System.out.println("Drawing Triangle");
    }
}

class Rectangle implements Shape {

    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

