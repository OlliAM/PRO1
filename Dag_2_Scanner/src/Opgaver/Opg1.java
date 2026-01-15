package Opgaver;

public class Opg1 {
    public static void main(String[] args) {
        int i1, i2, a=4, b=11, c=2;
        double d1, d2, r=4.0, s=11.0, t=2.0;

        /* Forventet output:
        * 2
        * 2
        * 2.0
        * 2.75
        * 2.75
        * 2.75
        * 1.375
        * 3
        * 3
        * 17
        * 20*/
        i1 = b/a; System.out.println(i1);
        c = (int) (s/r); System.out.println(c);
        d1 = b/a; System.out.println(d1);
        d2 = s/r; System.out.println(d2);
        d1 = b/r; System.out.println(d1);
        d2 = 11.0/4.0; System.out.println(d2);
        d1 = 11.0/a*c; System.out.println(d1); //Hvis alle expressions er samme niveau, går den altid venstre til højre
        //Dvs (11.0/a)*c
        i1++; System.out.println(i1);
        i1 = b%a; System.out.println(i1);
        i1 = 3+7*2; System.out.println(i1);
        i2 = (3+7)*2; System.out.println(i2);
    }
}
