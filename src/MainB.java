

public class MainB {
    public static void main(String[] args) {
        Shape shape1 = new Shape();
        Shape shape2 = new Shape(5, 10);
        Shape shape3 = new Shape(3,6,9);
        Shape shape4 = new Shape(shape3);
    }
}
