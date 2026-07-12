import java.util.*;

public class Q9 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int prime = sc.nextInt();

        boolean notprime = false;

        if(prime<=1){
            notprime = true;
        }else{
            for(int i=2;i<prime;i++){
                if(prime%i==0){
                    notprime = true;
                    break;
            }
        }

            if(notprime){
                System.out.println("Its Not A Prime Number");
            }else{
                System.out.println("Its A Prime Number.");
            }
        sc.close();
        }
    }
}