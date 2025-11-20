public class Rectangle {
    private double width;
    private double height;

    public double getWidth() {
        return width;
    }

    public void setWidth(double w) {
        if (w < 0) {
            throw new IllegalArgumentException();
        }
        width = w;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double h) {
        if (h < 0) {
            throw new IllegalArgumentException();
        }
        height = h;
    }

    public double area() {
        return width * height;
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();

        r1.setWidth(5);
        r1.setHeight(10);

        r2.setWidth(3);
        r2.setHeight(7);

        r1.setWidth(8);
        r1.setHeight(12);

        r2.setWidth(6);
        r2.setHeight(9);

        System.out.println("Aire du rectangle 1 : " + r1.area());
        System.out.println("Aire du rectangle 2 : " + r2.area());
    }
}
