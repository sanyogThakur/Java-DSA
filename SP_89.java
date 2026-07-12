public class SP_89 {

    public static int pair(int n){
        if(n == 1 || n == 2){
            return n;
        }

        //single
        int singel = pair(n-1);
        //pair
        int pair = (n-1) * pair(n-2);

        //Total Pair
        int finall = singel + pair;

        return finall;
    }

    public static void main(String[] args) {
        System.out.println(pair(3));
    }
}
