import java.util.*;

public class SP_171 {

    public static void prefixToPost(String a){
        Stack<String> box = new Stack<>();

        int i = a.length()-1;
        while(i>=0){
            char element = a.charAt(i);

            if(Character.isLetterOrDigit(element)){
                box.push(Character.toString(element));
            }else{
                String fT = box.pop();
                String sT = box.pop();
                String result = fT + sT + element;
                box.push(result);
            }
            i--;
        }
        System.out.println(box.peek());
    }

    public static void main(String[] args) {
        String expr = "/-AB*+DEF";
        prefixToPost(expr);
    }
}
