import java.util.*;

public class SP_140 {

    public static String reveString(String str){
        int idx = 0;
        int n = str.length()-1;
        Stack<Character> box1 = new Stack<>();

        //putting one by one element/character feching from string which was provide by user as (str)
        while (idx <=n) {
            box1.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder("");

        while (!box1.empty()) {
            char element = box1.pop();
            result.append(element);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String name = "sanyog";

        String ans = reveString(name);
        System.out.print(ans);
    }
}
