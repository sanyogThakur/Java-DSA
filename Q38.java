import java.util.*;

public class Q38 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 0;
        int b = 1;
        int c = 0;

        for(int i=1;i<=n;i++){
            System.out.println(a);
            c = a+b;
            b = a;
            a = c;
        }
        sc.close();
    }
}
