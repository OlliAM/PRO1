public class Opg1_1 {
    public static void main(String[] args) {
        printOddNumbers(1, 100);
    }

    public static void printOddNumbers(int lower, int upper){
        if(lower % 2 == 0) {
            lower++;
        }
        for(int i = lower; i <= upper; i+= 2) {
            System.out.println(i);
        }
    }
}
