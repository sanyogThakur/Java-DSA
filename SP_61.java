public class SP_61 {
    public static void main(String[] args) {
        String random = "NOiN";
        int n=random.length();
        boolean Ans = true;

        for(int i=0;i<n/2;i++){
            if(random.charAt(i) != random.charAt(n-1-i)){
                Ans = false;
                break;
            }
        }

        System.out.println(Ans);


    }
}
