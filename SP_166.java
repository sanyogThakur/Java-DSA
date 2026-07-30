import java.util.Stack;

public class SP_166 {

    public static void ItoPostfix(StringBuilder exp){
        StringBuilder Postfix = new StringBuilder("");
        Stack<Character> box = new Stack<>();

        for(int i=0;i<exp.length();i++){
            char curr = exp.charAt(i);

            if(curr == '('){
                box.push(curr);
            }
            //if character is A-Z or small a-z or 0-9 
            else if(curr >= 'A' && curr <= 'Z' || curr >= 'a' && curr <= 'z' || curr >= '0' && curr <= '9'){
                Postfix.append(curr);
            }
            //In This Block we solve Braket Operater Specifically 
            else if(curr == ')'){
                while (!box.isEmpty() && box.peek() != '(') {
                    Postfix.append(box.pop());
                }

                if(!box.isEmpty()){
                    box.pop();
                }
            }
            //In This Block, Operater are Add in Stack in Precedence vice
            else{
                while (!box.isEmpty() && box.peek() != '(' && (priority(box.peek()) > priority(curr) || (priority(box.peek()) == priority(curr) && curr != '^'))) {
                    Postfix.append(box.pop());
                }

                box.push(curr);
            }
        }
        
        while (!box.isEmpty()) {
            Postfix.append(box.pop());
        }

        System.out.println(Postfix);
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
        StringBuilder exp = new StringBuilder("a+b*(c^d-e)");

        ItoPostfix(exp);
    }
}
