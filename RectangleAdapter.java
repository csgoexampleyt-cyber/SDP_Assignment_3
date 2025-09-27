public class RectangleAdapter implements Shape {
    private final Rectangle Rectangle;

    public RectangleAdapter(Rectangle Rectangle) {
        this.Rectangle = Rectangle;
    }

    @Override
    public void draw() {
        Rectangle.renderShape();
    }
}