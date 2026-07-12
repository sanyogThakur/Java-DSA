public class SP_69 {

    public static void ith_bit(int x,int i){
        int bit_mask = 1;

        if((x & (bit_mask<<i)) == 0){
            System.out.println(0);
        }else{
            System.out.println(1);
        }
    }
    public static void main(String[] args) {
        int n = 000101;
        int i = 2;
        
        ith_bit(n, i);
    }
}
