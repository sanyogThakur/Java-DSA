import java.util.*;

public class SP_005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Digit");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Digit");
        int b = sc.nextInt();
        System.out.println("Enter Operater You Want Perform");
        String operator = sc.next();

        switch(operator){
            case "*": System.out.println("Result :- "+ (a*b));
            break;
            case "/": System.out.println("Result :- "+ (a/b));
            break;
            case "+": System.out.println("Result :- "+ (a+b));
            break;
            case "-": System.out.println("Result :- "+ (a-b));
            break;
            case "%": System.out.println("Result :- "+ (a%b));
            break;
            default : System.out.println("Enter A Valid Operater");
        }

        sc.close();
    }
}
