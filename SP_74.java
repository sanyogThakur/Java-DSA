public class SP_74 {
    public static void power_check(int n){
        if((n & (n-1)) == 0){
            System.out.println("The Given Number "+n+" Has Power Of Two.");
        }else{
            System.out.println("The Given Number "+n+" Has Not Power Of Two.");
        }
    }
    public static void main(String[] args) {
        power_check(7);
    }
}
