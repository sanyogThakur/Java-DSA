public class SP_108 {

    public static void subset(String a, String ans, int idx){
        //base condition
        if(idx == a.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            return;
        }
        

        //Yes Condition
        subset(a, ans+a.charAt(idx), idx+1);
        //No condition
        subset(a, ans, idx+1);
    }

    public static void main(String[] args) {
        String word = "abc";

        subset(word, "", 0);
    }
}

