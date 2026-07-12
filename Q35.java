import java.util.*;

public class Q35 {
    public static void main(String[] args) {
        
        boolean limit = true;
        int postive = 0;
        int negative = 0;
        int zero = 0;

        Scanner sc = new Scanner(System.in);
        
        while (limit) {
            
            System.out.println("Enter a Number");
            int a = sc.nextInt();

            if(a>0){
                postive++;
            }else if(a==0){
                zero++;
            }else{
                negative++;
            }

            System.out.println("You Want To Enter Again Number (y/n)");
            String Ans = sc.next();
            if(Ans.equalsIgnoreCase("y")){
                limit = true;
            }else{
                limit = false;
            }
        }
        System.out.println("!!!Result!!!");
        System.out.println("Positive :- "+postive+" Negative :- "+negative+" Zero :- "+zero);
        sc.close();

    }
}
