public class SP_68{
    public static void main(String[] args) {
        int n = 10;
        int last_digit;

        // last_digit = n % 10;

        last_digit = n & 1; //didi's code

        if(last_digit == 0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
    }
}