// Anonymous Inner Class

abstract class Shape {
    abstract void draw();
}

public class Main15 {
    public static void main(String[] args) {

        // Anonymous Inner Class
        Shape s = new Shape() {
            void draw() {
                System.out.println("Drawing Circle");
            }
        };

        s.draw();
    }
}