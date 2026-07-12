public class SP_67 {
    public static void main(String[] args) {
        StringBuilder first = new StringBuilder("race");
        StringBuilder second = new StringBuilder("care");
        boolean ans = true;
        int n = first.length();
        int m = second.length();

        if(n != m){
            ans = false;
        }
        else{
            for(int i=0;i<n;i++){
                char ch = first.charAt(i);
                int count_f = 1;
                for(int j=i+1;j<n;j++){
                    if(ch == first.charAt(j)){
                        count_f++;
                    }
                }

                int count_s = 0;
                for(int j=0;j<n;j++){
                    if(ch == second.charAt(j)){
                        count_s++;
                    }
                }

                if(count_f != count_s){
                    ans = false;
                    break;
                }
            }
        }

        if(ans){
            System.out.println("String Are Anagram");
        }else{
            System.out.println("String are Not Anagram");
        }
    }
}
