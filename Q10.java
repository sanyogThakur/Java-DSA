import java.util.*;

public class Q10 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your First Number:-");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number:-");
        int b = sc.nextInt();

        System.out.println("Enter Which Opration You Want(+,-,*,/,%):-");
        char c;
        boolean symbol = true;
        do {
            c = sc.next().charAt(0);
            if(c=='+' || c=='-' || c=='*' || c=='/' || c=='%'){
                symbol = false;
            }else{
                System.out.println("Enter A Valid Opreter!");
            }
        } while (symbol);

        float finall;

        switch (c) {
            case '+':
                finall = a+b;
                System.out.println("Sum of "+a+" And "+b+" Is:- "+finall);
                break;
            case '-':
                finall = a-b;
                System.out.println("Subtraction of "+a+" And "+b+" Is:- "+finall);
                break;
            case '*':
                finall = a*b;
                System.out.println("Multiplication of "+a+" And "+b+" Is:- "+finall);
                break;
            case '/':
                finall = a/b;
                System.out.println("division of "+a+" And "+b+" Is:- "+finall);
                break;
            case '%':
                finall = a%b;
                System.out.println("Modulo of "+a+" And "+b+" Is:- "+finall);
                break;
        }
        sc.close();
    }
}