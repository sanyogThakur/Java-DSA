import java.util.*;

public class SP_197{

    public static Boolean Palin(int n){
        return (n == revPalin(n));
    }

    //Helper Function For Palin Function
    public static int revPalin(int n){
        if(n%10 == n){
            return n;
        }
        int digit = DigitCount(n);

        //Last Digit
        int LD = n % 10;

        return LD * (int)Math.pow(10, digit) + revPalin(n/10);
    }

    //Helper For revPalin Function
    public static int DigitCount(int n){
        return (int) Math.log10(n);
    }

    public static void main(String[] args) {
        System.out.println(Palin(123321));
    }
}