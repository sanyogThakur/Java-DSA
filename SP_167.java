import java.util.Stack;

public class SP_167 {

    public static void ItoPrefix(String Infix){

        //step 1 - reverse Infix
        StringBuilder revInfix = new StringBuilder(Infix);
        revInfix.reverse();
        for(int i=0;i<revInfix.length();i++){
            if(revInfix.charAt(i) == ')'){
                revInfix.setCharAt(i, '(');
            }else if(revInfix.charAt(i) == '('){
                revInfix.setCharAt(i, ')');
            }
        }

        //step 2 - Convert revInfix To Postfix
        StringBuilder Postfix = new StringBuilder("");
        Stack<Character> box = new Stack<>();

        for(int i=0;i<revInfix.length();i++){
            char element = revInfix.charAt(i);

            if(element == '('){
                box.push(element);
            }else if(element >= 'A' && element <= 'Z' || element >= 'a' && element <= 'z' || element >= '0' && element <= '9'){
                Postfix.append(element);
            }else if(element == ')'){
                while(!box.isEmpty() && box.peek() != '('){
                    Postfix.append(box.pop());
                }
                box.pop();
            }else{
                while(!box.isEmpty() && box.peek() != '(' && (priority(element) < priority(box.peek()) ||  priority(element) == priority(box.peek()) && element != '^') ){
                    Postfix.append(box.pop());
                }
                box.push(element);
            }
        }

        while(!box.isEmpty()){
            Postfix.append(box.pop());
        }

        //step 3 - reverse Postfix
        System.out.println(Postfix.reverse());
    }

        public static int priority(char a){
        if(a == '^'){
            return 3;
        }else if(a == '*' || a == '/'){
            return 2;
        }else if(a == '+' || a == '-'){
            return 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        String exp = "(A+B)*C-D+F";

        ItoPrefix(exp);
    }
}
