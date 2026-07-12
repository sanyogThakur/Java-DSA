import java.util.*;

public class Q33 {
    
    public static void vote(int a){
        if(a>=18){
            System.out.println("You Can Vote!");
        }else{
            System.out.println("You Can't Vote!!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age :-");
        int age = sc.nextInt();
        
        vote(age);
        sc.close();
    }
}
