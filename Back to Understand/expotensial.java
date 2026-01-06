public class expotensial {
    static int exponent(int m, int n){
        if (n == 0){
            return 1;
        }return m * exponent(m, n-1);}

    public static void main(String[] args) {
        int n = 10;
        int m = 2;
        System.out.println(exponent(m, n));
    }
    
}
