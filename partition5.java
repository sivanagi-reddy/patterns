public class partition5 {
    static void main(String[] args) {
        partition(4);

    }public static void partition(int a){
        for (int i = 1; i < 2*a; i++) {
            if(i<=a){
                for (int j = 1; j <=i ; j++) {
                    System.out.print(" * ");


                }
            }else if(i>a){
                for (int k = 1; k <=2*a-i ; k++) {
                    System.out.print(" *");
                }
            }
            System.out.println();
        }

    }
}
//*
// *  *
// *  *  *
// *  *  *  *
// * * *
// * *
// *