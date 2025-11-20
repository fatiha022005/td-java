public class Rectangle {
    public double width;
    public double height;
}

public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();

        r1.width = 5;
        r1.height = 10;

        r2.width = 3;
        r2.height = 7;

        r1.width = 8;
        r1.height = 12;

        r2.width = 6;
        r2.height = 9;

        System.out.println("Aire du rectangle 1 : " + (r1.width * r1.height));
        System.out.println("Aire du rectangle 2 : " + (r2.width * r2.height));
    }
}
