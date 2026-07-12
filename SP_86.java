public class SP_86 {

    public static int optimizedPower(int x, int n){
        if(n == 0){
            return 1;
        }
        int halfpower = optimizedPower(x, n/2);
        int fullpower = halfpower * halfpower;

        // n is odd
        if(n%2 == 1){
            fullpower = x * fullpower;
            return fullpower;
        }

        return fullpower;
    }

    public static void main(String[] args) {
        int x=2;
        int n=10;

        System.out.println(optimizedPower(x, n));
    }
}
