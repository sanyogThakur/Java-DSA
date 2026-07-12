import java.util.*;

public class Q43 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

    String[] names = new String[x];
    int StringLenght = 0;

    for(int i=0;i<x;i++){
        names[i] = sc.next();
        StringLenght += names[i].length();
    }
        
    System.out.println(StringLenght);

        sc.close();
    }
}
