public class SP_93 {
    public static int count(String word, int idx){
        //base case
        if(idx == word.length()){
            return 0;
        }

        return 1 + count(word, idx+1);
    }
    public static void main(String[] args){
        String name = "Sanyog";         
        System.out.println(count(name, 0));
    }
}
