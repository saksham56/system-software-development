public class Rectangle extends Shape {
    private int width;

    private int height;

    public Rectangle(int width, int height) {
        this(4, width, height);
    }

    protected Rectangle(int sides, int width, int height) {
        super(sides);
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Rectangle [width=" + width + ", height=" + height
                + ", area=" + getArea() + ", sides=" + getSides() + "]";
    }
}
