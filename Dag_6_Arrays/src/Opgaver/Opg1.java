package Opgaver;

import java.util.Arrays;

public class Opg1 {
    public static void main(String[] args) {
        int[] a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        System.out.println("a: " + Arrays.toString(a));

        int[] b = {2, 44, -23, 99, 8, -5, 7, 10, 20, 30};
        System.out.println("b: " + Arrays.toString(b));

        int[] c = new int[10];
        for (int i = 0; i < 10; i++) {
            c[i] = i;
        }
        System.out.println("c: " + Arrays.toString(c));

        int[] d = new int[10];
        for (int i = 0; i < 10; i++) {
            d[i] = i * 2 + 2;
        }
        System.out.println("d: " + Arrays.toString(d));

        int[] e = new int[10];
        for (int i = 0; i < 10; i++) {
            e[i] = i * (i+2) + 1;
        }
        System.out.println("e: " + Arrays.toString(e));

        int[] f = new int[10];
        for (int i = 0; i < 10; i++) {
            f[i] = i % 2;
        }
        System.out.println("f: " + Arrays.toString(f));

        int tal = 0;
        int[] g = new int[10];
        for (int i = 0; i < 10; i++){
            if(i > 4) {
                g[i] = tal++;
            }
            else g[i] = i;
        }
        System.out.println("g: " + Arrays.toString(g));

        int[] h = new int[10];
        for (int i = 0; i < 10; i++) {
            if(i == 0) {
                h[i] = i;
            }
            else if(i % 2 == 0) {
                h[i] = h[i-1] + 1;
            }
            else h[i] = h[i-1] + 3;
        }
        System.out.println("h: " + Arrays.toString(h));
    }
}
