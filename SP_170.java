import java.util.*;

public class SP_170 {

    public static void postToPrefix(String a){
        Stack<String> box = new Stack<>();

        int i = 0;
        while(i<a.length()){
            char element = a.charAt(i);

            if(Character.isLetterOrDigit(element)){
                box.push(Character.toString(element));
            }else{
                String fT = box.pop();
                String sT = box.pop();
                String result = element + sT + fT;
                box.push(result);
            }
            i++;
        }
        System.out.println(box.peek());
    }

    public static void main(String[] args) {
        String expr = "AB-DE+F*/";
        postToPrefix(expr);
    }
}