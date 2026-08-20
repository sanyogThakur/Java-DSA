public class SP_24 {

    public static void DeciToBina(int x){
        int Binary_Num=0;
        int power = 0;
        int quotient;

        while(x>0){
            if(x%2==0){
                quotient = 0;
                Binary_Num += quotient * (int)Math.pow(10, power);
            }else{
                quotient = 1;
                Binary_Num += quotient * (int)Math.pow(10, power);
            }
            power++;

            x/=2;
        }
        System.out.println(Binary_Num);
    }
    
    public static void main(String[] args) {
        DeciToBina(11);
    }
}

//rather than this 

/*if(x%2==0){
                quotient = 0;
                Binary_Num += quotient * (int)Math.pow(10, power);
            }else{
                quotient = 1;
                Binary_Num += quotient * (int)Math.pow(10, power);
            }
*/

// use This

// int rem = x%2;
// Binary_Num += rem * (int)Math.pow(10, power);
