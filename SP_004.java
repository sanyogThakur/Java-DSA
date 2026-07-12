import java.util.*;

public class SP_004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your income :- ");
        int income = sc.nextInt();

        if(income < 500000){
            System.out.println("Your tax is: 0");
        }
        else if(income < 1000000){
            System.out.println("Your Tax is: "+income*0.2);
        }
        else{
            System.out.println("Your Tax is: "+income*0.3);
        }
        sc.close();
    }
}
