public class Client {
    public static void main(String[] args) {
        Shape rectangle = new RectangleAdapter(new Rectangle());
        Shape circle = new Circle();
        rectangle.draw();
        circle.draw();
    }
}