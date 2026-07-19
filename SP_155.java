import java.util.*;

public class SP_155{

    public static void nonRepeat(String a){
        Queue<Character> q = new LinkedList<>();
        int freq[] = new int[26];

        for(int i=0;i<a.length();i++){
            char ch = a.charAt(i);
            freq[ch - 'a']++;
            q.add(ch);
            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.remove();
            }

            if(q.isEmpty()){
                System.out.print(-1+" ");
            }else{
                System.out.print(q.peek()+" ");
            }
        }

    }

    public static void main(String[] args) {
        String str = "aabccxb";
        nonRepeat(str);
    }
}