public class Opg1_2 {
    public static void main(String[] args) {
        multipleOfThree(3, 300);
    }

    public static void multipleOfThree(int lower, int upper){
        while(lower % 3 != 0) {
            lower++;
        }
        while(upper % 3 != 0) {
            upper--;
        }
        for(int i = upper; i >= lower; i-= 3) {
            System.out.println(i);
        }
    }
}
