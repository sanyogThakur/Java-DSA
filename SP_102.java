public class SP_102 {

    public static void Swapper(int x, int y){

        System.out.println("Before Swap");
        System.out.println("x : "+x);
        System.out.println("y : "+y);

        x = x ^ y;
        y = x ^ y;
        x = x ^ y;

        System.out.println("After Swap");
        System.out.println("x : "+x);
        System.out.println("y : "+y);
    }

    public static void main(String[] args) {
        int a=5;
        int b=6;

        Swapper(a, b);
    }
}
