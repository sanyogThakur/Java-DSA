import java.util.*;;

public class SP_144 {

    public static Boolean Valid(String a){
        Stack<Character> box1 = new Stack<>();
        //string if it's empty
        if(a.length() == 0){
            return false;
        }

        for(int i=0;i<a.length();i++){
            char element = a.charAt(i);
            //special case if string start from closing braket direcly
            if(a.charAt(0) == ')' || a.charAt(0) == ']' || a.charAt(0) == '}'){
                return false;   
            }

            //stacking opening element in stack 
            if(element == '(' || element == '{' || element == '['){
                box1.push(element);
            }else{
                if(!box1.isEmpty()){
                    return false;
                }
                if(box1.peek() == '(' && element == ')' || 
                   box1.peek() == '[' && element == ']' ||
                   box1.peek() == '{' && element == '}' ){
                    box1.pop();
                }else{
                    return false;
                }
            }
        }

        if(!box1.isEmpty()){
            return false;
        }else{
            return true;
        }

    }

    public static void main(String[] args) {
        String key = "([{}])";

        System.out.println(Valid(key));
    }    
}
