public class SP_64 {
    public static void main(String[] args) {
        StringBuilder myname = new StringBuilder("sanyog Kishor thakur");
        int n=myname.length();
        StringBuilder Upp_myname = new StringBuilder("");

        char ch = Character.toUpperCase(myname.charAt(0));
        Upp_myname.append(ch);

        for(int i=1;i<n;i++){
            ch = myname.charAt(i);

            if(ch == ' ' && i < n-1){
                Upp_myname.append(myname.charAt(i));
                i++;
                Upp_myname.append(Character.toUpperCase(myname.charAt(i)));
            }else{
                Upp_myname.append(myname.charAt(i));
            }
        }
        System.out.println(Upp_myname);
    }
}
