package Opgave_6.src;

import java.io.IOException;
import java.math.BigDecimal;

public class TestFilUtil {
    public static void main(String[] args) throws IOException {
        String fil1 = "C:\\Users\\olli9\\Skrivebord\\Datamatiker\\Sem1\\Pro1\\Projekter\\Pro1\\Dag_22_Exceptions_Og_Filer\\src\\Opgave_6\\txt\\10.txt";
        String fil2 = "C:\\Users\\olli9\\Skrivebord\\Datamatiker\\Sem1\\Pro1\\Projekter\\Pro1\\Dag_22_Exceptions_Og_Filer\\src\\Opgave_6\\txt\\2500.txt";
        FilUtil filUtil = new FilUtil();
        System.out.println("Max for 10.txt: " + filUtil.max(fil1));
        System.out.println("Max for 2500.txt: " + filUtil.max(fil2));
        System.out.println("Min for 10.txt: " + filUtil.min(fil1));
        System.out.println("Min for 2500.txt: " + filUtil.min(fil2));
        System.out.println("Gennemsnit for 10.txt: " + filUtil.gennemsnit(fil1));
        System.out.println("Gennemsnit for 2500.txt: " + filUtil.gennemsnit(fil2));
    }
}
