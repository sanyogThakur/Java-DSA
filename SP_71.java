public class SP_71 {
    public static void main(String[] args) {
        int n = 0b010101;
        int i = 2;

        int Ans = (n & (~(1<<i)));

        System.out.println(Integer.toBinaryString(Ans));
    }
}
