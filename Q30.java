import java.util.*;

public class Q30 {

    public static void odd(int x){
        for(int i=1;i<=x;i++){
            if(i%2==1){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number:- ");
        int n = sc.nextInt();

        odd(n);
        sc.close();
    }    
}
