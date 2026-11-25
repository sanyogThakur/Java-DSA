public class SP_208 {
    public static void main(String[] args) {
        String str = "abc";
        Subset("", str);
    }

    public static void Subset(String p, String up){
        if(up.length() == 0){
            System.out.print(p+" ");
            return;
        }

        char ch = up.charAt(0);

        for(int i=0;i<=p.length();i++){
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            Subset(f+ch+s , up.substring(1));
        }
    }
}