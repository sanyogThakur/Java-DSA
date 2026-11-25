import java.util.ArrayList;
import java.util.List;

/* In This Question Process(p) Variable we dont want it has no use in recursion calls */

public class SP_209 {

    public static List<String> Permutation(/*StringBuilder p,*/ String up, List<String> List, String curr){
        if(up.isEmpty()){
            List.add(curr);
            return List;
        }

        char Num = up.charAt(0);
        //p.append(Num);

        int digit = Num-'0';
        for(int i=(digit-1)*3;i<digit*3;i++){
            if(digit == 26){
                continue;
            }
            char ch = (char) ('a' + i);
            Permutation(/*p,*/ up.substring(1), List,curr+ch);
        }

        return List;
    }

    public static void main(String[] args) {
        List<String> list = Permutation(/*new StringBuilder(""),*/"12",new ArrayList<String>(),"");

        while(!list.isEmpty()){
            System.out.print(list.remove(0)+" ");
        }
    }
}
