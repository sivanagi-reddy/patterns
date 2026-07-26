public class partition4 {
    static void main(String[] args) {
   partition(5);
    }
    public static void partition(int a){
        for (int i = 1; i <=a ; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(j);

            }
            System.out.println();
        }
    }
}
//1
//12
//123
//1234
//12345
