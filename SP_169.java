import java.util.*;

public class SP_169{

    public static void PrefixtoI(String a){
        Stack<String> box = new Stack<>();
        String result = "";

        int i = a.length()-1;
        while(i>=0){
            char element = a.charAt(i);
            if(Character.isLetterOrDigit(element)){
                box.push(Character.toString(element));
            }else{
                String fT = box.pop();
                String sT = box.pop();
                result = "("+fT + element +sT +")";
                box.push(result);
            }
            i--;
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        String exp = "*+PQ-MN";

        PrefixtoI(exp);
    }
}
