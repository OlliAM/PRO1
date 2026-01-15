import java.util.Scanner;

public class AppOliverM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Indtast fornavn");
        String fornavn = scanner.nextLine();

        System.out.println("Indtast ugentlig energi-indtag i kJ");
        double energiIndtagPrUge = scanner.nextDouble();

        double kcalPrDag = (energiIndtagPrUge/7)/4.184;
        System.out.println("Energiindtaget omregnet: " + kcalPrDag + " kcal pr. dag");

        double burgerMenuKalorier = 1406;
        System.out.println("Energiindtaget svarer til " + kcalPrDag/burgerMenuKalorier + " burgermenuer pr. dag");

        String aktivitetsniveau;

        if(kcalPrDag < 2300) {
            aktivitetsniveau = "Lav aktivitet";
        }
        else if(kcalPrDag < 2600) {
            aktivitetsniveau = "Moderat aktivitet";
        }
        else {
            aktivitetsniveau = "Høj aktiviet";
        }

        System.out.println(fornavn + ", med dit energiindtag forventes aktivitetsniveauet: " + aktivitetsniveau);
    }
}
