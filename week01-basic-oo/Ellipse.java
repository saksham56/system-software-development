public class Ellipse extends Rectangle {
    public Ellipse(int width, int height) {
        super(0, width, height);
    }

    @Override
    public int getArea() {
        return (int) Math.round(Math.PI * (getWidth() / 2.0) * (getHeight() / 2.0));
    }

    @Override
    public String toString() {
        return "Ellipse [width=" + getWidth() + ", height=" + getHeight()
                + ", area=" + getArea() + ", sides=" + getSides() + "]";
    }
}
