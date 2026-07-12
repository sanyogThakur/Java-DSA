import java.util.*;

public class Q39 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size Of Array");
        int n = sc.nextInt();

        int random[] = new int[n];

        //input
        for(int i=0;i<n;i++){
            random[i] = sc.nextInt();
        }

        System.out.println("Enter a Number To Match");
        int m = sc.nextInt();

        for(int i=0;i<n;i++){
            if(m == random[i]){
                System.out.println("The Number You Given "+m+" Is At Index "+i);
            }
        }

        sc.close();
    }
}