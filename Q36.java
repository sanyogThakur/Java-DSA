import java.util.*;

public class Q36 {
    public static void power(int a, int b){
        int Ans = 1;
        for(int i=1;i<=b;i++){
            Ans = Ans * a;
        }
        System.out.println();
        System.out.println("!!! Result !!!");
        System.out.println(Ans);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number :- ");
        int x = sc.nextInt();
        System.out.println("Enter What You Want Power");
        int y = sc.nextInt();

        power(x,y);
        sc.close();
    }
}
