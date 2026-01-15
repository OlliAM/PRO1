package Opgave1_og_2;

public class Person {
    private String name;
    private String title;
    private boolean isSenior;

    public Person(String name, String title, boolean isSenior) {
        this.name = name;
        this.title = title;
        this.isSenior = isSenior;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isSenior() {
        return isSenior;
    }

    public void setSenior(boolean senior) {
        isSenior = senior;
    }

    public String toString() {
        String s = title + " " + name;
        if (isSenior) {
            s += " (senior)";
        }
        return s;
    }
}
