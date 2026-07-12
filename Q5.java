import java.util.*;

public class Q5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int table = sc.nextInt();
        System.out.println("");
    
        int finall = 0;

        for(int i=1;i<=10;i++){
            finall = i*table;
            System.out.println(finall);
        }
        sc.close();
    }
}

