public class Driver {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 3);
        Rectangle r2 = new Rectangle(10, 2);
        System.out.println(r1);
        System.out.println(r2);
        r1.setWidth(7);
        System.out.println("After setWidth(7): " + r1);

        Circle c1 = new Circle(1);
        Circle c2 = new Circle(5);
        System.out.println(c1);
        System.out.println(c2);

        Ellipse e1 = new Ellipse(10, 4);
        Ellipse e2 = new Ellipse(6, 6);
        System.out.println(e1);
        System.out.println(e2);
    }
}
