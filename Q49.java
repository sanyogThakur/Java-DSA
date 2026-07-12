import java.util.*;

public class Q49 {

    public static void Power_Function(int x){
        int Ans = 0;
        boolean loop = true;

    while (loop) {
        Ans = x/2;
        x = Ans;
        if(x==2){
            System.out.println("This Number Is Power Of 2.");
            break;
        }
        if(x%2==1){
            System.out.println("The Given Number Is Not Power Of 2.");
            break;
        }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("`Enter A Number To See It's Two Power Or Not");
        int number = sc.nextInt();

        Power_Function(number);

        sc.close();
    }
}
