public class SP_87 {

    public static int tiling(int n){

        if(n == 1 || n == 0){
            return 1;
        }

        int vertical = tiling(n-1);
        int horizontal = tiling(n-2);

        int final_ways = vertical + horizontal;

        return final_ways;
    } 
    public static void main(String[] args) {
        System.out.println(tiling(3));
    }
}