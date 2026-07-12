public class SP_70 {
    public static void main(String[] args) {
        int n = 0b10101 ;
        int i = 3;

        int ans = n | (1<<i) ;

        System.out.println(Integer.toBinaryString(ans));
    }
}
