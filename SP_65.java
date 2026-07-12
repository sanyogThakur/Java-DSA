public class SP_65 {
    public static void main(String[] args) {
        StringBuilder code = new StringBuilder("aaabbbcc");
        int n=code.length();
        StringBuilder short_code = new StringBuilder("");

        for(int i=0;i<code.length();i++){
            Integer count = 1;

            while (i < n-1 && code.charAt(i) == code.charAt(i+1)) {
                count++;
                i++;
            }

            // short_code.append(code.charAt(i));
            if(count > 1){
                short_code.append(code.charAt(i));
                short_code.append(count.toString());
            }else{
                short_code.append(code.charAt(i));
            }
        }

        System.out.println(short_code);
    }
}
