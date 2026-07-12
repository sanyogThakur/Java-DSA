import java.util.*;

public class Q44 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String Original= sc.next();
        String result ="";

        for(int i=0;i<Original.length();i++){
            if(Original.charAt(i)=='e' || Original.charAt(i)=='E'){
                result += 'i';
            }else{
                result += Original.charAt(i);
            }
        }

        System.out.println(result);

        sc.close();

        
    }
}
