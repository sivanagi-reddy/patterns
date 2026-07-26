public class partitiob5 {
    static void main(String[] args) {
        partition(5);
        
        
    }
    public static void partition(int a){
        for (int i = 0; i < 2*a; i++) {

            int toatlcosinrow= i<=a?i:2*a-i;

            for (int j = 1; j <=toatlcosinrow ; j++) {
                System.out.print("* ");
                
            }
            System.out.println();

        }

        
    }
}
