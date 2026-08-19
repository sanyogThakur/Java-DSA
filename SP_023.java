public class SP_23 {

    public static int BinaToDeci(int x){
        int decimal = 0;
        int Last_digit = 0;

        for(int i=0;x>0;i++){
            Last_digit = x%10;
            decimal = (decimal + (Last_digit * (int)Math.pow(2,i)));
            x = x/10;
        }
        return decimal;
    }
    public static void main(String[] args) {
        int n=111;
        
        int Ans = BinaToDeci(n);

        System.out.println(Ans);
    }
}
