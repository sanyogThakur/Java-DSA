import java.util.Stack;

public class SP_179 {

    public static void kDigit(String a, int k){
        Stack<Character> box = new Stack<>();
        if(k == a.length()-1){
            System.out.println("");
            return;
        }else if(k == 0){
            System.out.println(a);
            return;
        }

        for(int i=0;i<a.length();i++){
            char current = a.charAt(i);

            while(!box.isEmpty() && k > 0 && current <= box.peek()){
                box.pop();
                k--;
            }
            
            if(box.isEmpty() || k==0 || current > box.peek()){
                box.push(current);
            }
        }

        //Reversing Part
        Stack<Character> box2 = new Stack<>();

        while(!box.isEmpty()){
            box2.push(box.pop());
        }

        while(!box2.isEmpty()){
            System.out.print(box2.pop());
        }
    }

    public static void main(String[] args) {
        String num = "1432219";

        kDigit(num, 3);
    }
}
