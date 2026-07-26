public class partition3 {
    public static void main(String[] args) {
        part(5);

    }
    public static void part(int n){
        for (int i = 1; i<=n; i++) {
            for (int j = 1;j<= n-i+1 ; j++) {//n-r

                System.out.print( " * ");

            }
            System.out.println();
        }
    }
}
// *  *  *  *  *
// *  *  *  *
// *  *  *
// *  *
// *

