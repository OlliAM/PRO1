package Klasser;

public class Skraldespand {
    String type;
    String farve;
    String størrelse;
    boolean åben = false;
    boolean fyldt = false;

    public Skraldespand(String type, String farve, String størrelse) {
        this.type = type;
        this.farve = farve;
        this.størrelse = størrelse;
    }

    public void åben() {
        if(åben) {
            System.out.println("Skraldespanden er allerede åben");
        }
        else {
            åben = true;
            System.out.println("Skraldespanden er nu åben");
        }
    }

    public void luk() {
        if(!åben) {
            System.out.println("Skraldespanden er allerede lukket");
        }
        else {
            åben = false;
            System.out.println("Skraldespanden er nu lukket");
        }
    }

    public void fyld() {
        if(fyldt) {
            System.out.println("Du kan ikke putte mere skrald i");
        }
        else {
            fyldt = true;
            System.out.println("Skraldespanden er nu fyldt");
        }
    }

    public void tøm() {
        if(!fyldt) {
            System.out.println("Skraldespanden er allerede tom");
        }
        else {
            fyldt = false;
            System.out.println("Skraldespanden er nu tom");
        }
    }

    public String getFarve() {
        return farve;
    }

    public String getStørrelse() {
        return størrelse;
    }

    public boolean isFyldt() {
        return fyldt;
    }

    public boolean isÅben() {
        return åben;
    }

    public String getType() {
        return type;
    }
}

