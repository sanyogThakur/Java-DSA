import java.util.*;

public class SP_12 {
    public static void main(String[] args) {

        boolean check = true;
        int even_sum = 0;
        int odd_sum = 0;

        Scanner sc = new Scanner(System.in);

        while(check){
            System.out.println("Enter A Number ");
            int n=sc.nextInt();

            if(n%2==0){
                even_sum+=n;
            }else{
                odd_sum+=n;
            }

            System.out.println("Want to Enter Number Again (y/n)");
            sc.nextLine();
            String a = sc.nextLine();
            if(a.equalsIgnoreCase("N")){
                check = false;
            }
        }

        System.out.println("Even Sum : "+even_sum);
        System.out.println("Odd Sum : "+odd_sum);
        sc.close();
    }
}
