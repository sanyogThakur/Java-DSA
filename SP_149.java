import java.util.*;

public class SP_149{

    public static void Repeater(String a){
        Stack<Integer> nums = new Stack<>();
        Stack<String> word = new Stack<>();

        String current = "";

        for(int i=0;i<a.length();i++){
            char element = a.charAt(i);
            if(element == '['){
                word.push(current);
                current = "";
                continue;
            }else if(Character.isDigit(element)){
                int digit = element - '0';
                nums.push(digit);
            }else if(element == ']'){
                int repeats = nums.pop();
                current = word.pop() + current.repeat(repeats);
            }else{
                current += element;
            }
        }

        System.out.println(current);
        
    }

    public static void main(String[] args) {
        String str = "2[b3[v]]";
        
        Repeater(str);
    }
}