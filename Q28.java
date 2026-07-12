import java.util.*;

public class Q28 {

    public static void Factorial(int x){
        int Fact = 1;
        if(x <= 0){
            System.out.println("Invalide Number Please Enter Greter Then Zero!");
        }else{
            for(int i=1;i<=x;i++){
                Fact = Fact * i;
            }
            System.out.println("The Factorial of "+x+": "+Fact);
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Factorial(n);

        sc.close();
    }
}
