public class SP_106 {

    public static int Find_single(int a[]){

        // int xor = a[0] ^ a[1] ^ a[2] ^ a[3] ^ a[4];
        int xor = 0;

        for(int i=0;i<a.length;i++){
            xor = xor ^ a[i];
        }

        return xor;
    }

    public static void main(String[] args) {
        int nums[] = {4,2,1,2,1};

        System.out.println(Find_single(nums));
    }
}
