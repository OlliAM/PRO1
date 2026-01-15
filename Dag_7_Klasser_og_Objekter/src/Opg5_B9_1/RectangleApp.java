package Opg5_B9_1;

public class RectangleApp {
    public static void main(String[] args) {
        Rectangle defaultRect = new Rectangle();
        Rectangle rect1 = new Rectangle(4, 40);
        Rectangle rect2 = new Rectangle(3.5, 35.9);

        System.out.println(defaultRect);
        System.out.println(rect1);
        System.out.println(rect2);
    }
}
