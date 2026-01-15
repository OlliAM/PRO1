public class Opg3 {
        final static int MAX_ROWS = 10;

        public static void starPicture() {
            for (int row = 1; row <= MAX_ROWS; row++) {
                for (int star = 1; star <= row; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.println();
        }

        //**********
        //*********
        //********
        //*******
        //******
        //*****
        //****
        //***
        //**
        //*

        public static void starPictureA() {
            for (int row = MAX_ROWS; row >= 1; row--) {
                for (int star = 1; star <= row; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.println();
        }

        //---------*
        //--------**
        //-------***
        //------****
        //-----*****
        //----******
        //---*******
        //--********
        //-*********
        //**********

        public static void starPictureB() {
            for (int row = 1; row <= MAX_ROWS; row++) {
                for(int space = 1; space <= MAX_ROWS-row; space++) {
                    System.out.print(" ");
                }
                for (int star = MAX_ROWS-row; star < MAX_ROWS; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.println();
        }

        //**********
        //-*********
        //--********
        //---*******
        //----******
        //-----*****
        //------****
        //-------***
        //--------**
        //---------*

        public static void starPictureC() {
            for (int row = MAX_ROWS; row >= 1; row--) {
                for(int space = 1; space <= MAX_ROWS-row; space++) {
                    System.out.print(" ");
                }
                for (int star = MAX_ROWS-row; star < MAX_ROWS; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.println();
        }

        //----*
        //---***
        //--*****
        //-*******
        //*********
        //*********
        //-*******
        //--*****
        //---***
        //----*
    
        public static void starPictureD() {
            for (int row = 1; row < MAX_ROWS; row += 2) {
                for (int space = MAX_ROWS; space >= row; space -= 2){
                    System.out.print(" ");
                }
                for (int star = 1; star <= row; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int row = MAX_ROWS; row > 1; row -= 2) {
                for (int space = MAX_ROWS; space >= row; space -= 2){
                    System.out.print(" ");
                }
                for (int star = 1; star < row; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.println();
        }

        /**
         * @param args
         */
        public static void main(String[] args) {
//            starPicture();
//            starPictureA();
//            starPictureB();
//            starPictureC();
            starPictureD();
        }

    }
