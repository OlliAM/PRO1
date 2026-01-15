package Opgaver;

public class Opg18 {
    public static class Circ {
        double pi = Math.PI;
        double r;

        public Circ(double r) {
            this.r = r;
        }

        public double perimeter() {
            return 2 * r * pi;
        }

        private double area() {
            return r * r * pi;
        }
    }

    public static void main(String[] args) {
        Circ circ = new Circ(6.5);
        System.out.println(circ.perimeter());
        System.out.println(circ.area());
    }
}


