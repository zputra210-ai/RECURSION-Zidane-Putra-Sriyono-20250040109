public class fibonaci {
    static int sum(int n){
        if (n <= 1){
            return n;
        } return sum(n-1) + sum(n-2);}
    public static void main(String[] args) {
        for(int n =0; n<10; n++){
            System.out.print(" " + sum(n));
        }

        
    }
}
