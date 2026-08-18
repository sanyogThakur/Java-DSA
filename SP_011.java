import java.util.*;

public class SP_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your number");
        int n = sc.nextInt();

        boolean Ans=true;

        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                Ans = false;
                break;
            }
        }

        if(Ans){
            System.out.println("The Number "+n+" Is prime");
        }else{
            System.out.println("The Number "+n+" Is Not prime");
        }

        sc.close();
    }
}
