import java.util.*;

public class Q37 {

    public static void GCD(int a, int b){
        int Final_Ans = 1; // ✅ initialized outside so it’s always available

        if(a > b){
            for(int i = 1; i <= b; i++){
                if((a % i == 0) && (b % i == 0)){
                    Final_Ans = i; // ✅ store last common divisor
                }
            }
            System.out.println("The GCD Of Given Numbers Are : - " + Final_Ans);
        } else {
            for(int i = 1; i <= a; i++){
                if((a % i == 0) && (b % i == 0)){
                    Final_Ans = i; // ✅ same logic here
                }
            }
            System.out.println("The GCD Of Given Numbers Are : - " + Final_Ans);
        }
    }
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Digit");
        int x = sc.nextInt();
        System.out.println("Enter Your Second Digit");
        int y = sc.nextInt();

        GCD(x,y);

        sc.close();
    }
}
