import java.util.*;

public class SP_013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int Fact = 1;

        if(n == Fact){
            System.out.println("Factorial of "+n+" Is : "+Fact);
        }else{
            for(int i=2;i<=n;i++){
                Fact *=i;
            }
            System.out.println("Factorial of "+n+" Is : "+Fact);
        }
        sc.close();
    }
}
