public class count {
    static int sum(int num){
        if(num == 0){
            return 0;
        }return 1 + sum(num /10);
    }
    public static void main(String[] args) {
        int num = 100000;
        System.out.print(sum(num));
        
    }
    
}
