package Opgaver;

import java.awt.*;

public class Opg19 {
    public static class Rect {
        double w;
        double h;

        public Rect(double w, double h) {
            this.w = w;
            this.h = h;
        }

        public double perimeter() {
            return 2 * (w + h);
        }

        public double area() {
            return w * h;
        }
    }

    public static void main(String[] args) {
        Rect rect = new Rect(5.3, 8.6);
        System.out.println("perimeter: " + rect.perimeter());
        System.out.println("area: " + rect.area());
    }
}
