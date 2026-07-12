public class SP_72 {
    public static int clear_last(int n, int i){
        int bit_mask = (~0)<<i;

        return n & bit_mask;
    }
    public static void main(String[] args) {
        System.out.println(clear_last(15, 2));
    }
}