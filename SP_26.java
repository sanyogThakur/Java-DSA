public class SP_26 {

    public static void check_palin(int x){
        int original = x;
        int palindrom=0;
        int Last_digit = 0;
        // int power=2;
        
        while (x>0) {
            Last_digit = x%10;
            // palindrom += Last_digit * (int)Math.pow(10, power);
            palindrom = palindrom * 10 + Last_digit; 
            x/=10;
            // power--;
        }
        if(palindrom == original){
            System.out.println("The Given Number Is Palindrome");
        }else{
            System.out.println("The Given Number Is Not Palindrome");
        }
    }

    public static void main(String[] args) {
        check_palin(121);
    }
}
