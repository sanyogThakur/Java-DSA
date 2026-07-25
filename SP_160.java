import java.util.*;

public class SP_160 {

    // public static void binaryToN(int n,Queue<String> q){
    //     StringBuilder ans = new StringBuilder("");

    //     for(int i=1;i<=n;i++){
    //         int digit = i;
    //         while (digit>0) {
    //             if(digit%2==1){
    //                 ans.append("1");
    //                 digit /= 2;
    //             }else{
    //                 ans.append("0");
    //                 digit /= 2;
    //             }
    //         }

    //         ans = ans.reverse();
    //         q.add(ans.toString());
    //         ans.delete(0, ans.length());
    //     }
    // }

    public static void binaryToN(int n){
        Queue<String> q = new LinkedList<>();  
        q.add("1");

        for(int i=1;i<=n;i++){
            String curr = q.remove();
            System.out.println(curr);

            q.add(curr + "0");
            q.add(curr + "1");
        }
    }

    public static void main(String[] args) {
        int n = 8;

        binaryToN(n);
        
    }
}