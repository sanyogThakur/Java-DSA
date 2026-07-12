public class SP_73 {
    public static int clear_range(int n, int i, int j){
        int a = (~0) << (j+1);
        int b = (1 << i) - 1;
        int bitmask = a | b ;

        return n & bitmask;
    }
    public static void main(String[] args) {
        int n = 10;
        int i = 2;
        int j = 4;

        int ans = clear_range(n, i, j);
        System.out.println(Integer.toBinaryString(ans));
        
    }
}
