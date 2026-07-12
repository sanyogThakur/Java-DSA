import java.util.*;

public class SP_145 {

    public static Boolean Duplicates_Parentheses(String a){
        Stack<Character> box = new Stack<>();

        for(int i=0;i<a.length();i++){
            char element = a.charAt(i);
            if(element != ')'){
                box.push(element);
            }else{
                int count = 0;
                while (box.peek() != '(') {
                    box.pop();
                    count++;
                }

                if(count == 0){
                    return true;
                }
                box.pop();
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String key = "(a+b)";

        System.out.println(Duplicates_Parentheses(key));
    }
}
