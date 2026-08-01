import java.util.*;

public class SP_168{

    public static void PrefixtoI(String a){
        Stack<String> box = new Stack<>();
        String result = "";

        int i = 0;
        while(i<a.length()){
            char element = a.charAt(i);
            if(Character.isLetterOrDigit(element)){
                box.push(Character.toString(element));
            }else{
                String fT = box.pop();
                String sT = box.pop();
                result = "("+sT + element +fT +")";
                box.push(result);
            }
            i++;
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        String exp = "AB-DE+F*/";

        PrefixtoI(exp);
    }
}