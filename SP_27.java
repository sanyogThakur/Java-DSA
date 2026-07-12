public class SP_27 {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){

            //spaces
            for(int k=n-i;k>0;k--){
                System.out.print(" ");
            }

            //stars
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
         }
    }
}