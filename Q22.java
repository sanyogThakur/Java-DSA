public class Q22 {
    public static void main(String[] args) {
        
        //First Part Of Buterfly
        int n=4;

        for(int i=1;i<=n;i++){
            //Stars For First Part
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            //Spances
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }

            //Stars For Second Part
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }



        // //Second Part Of Buterfly



        
        for(int i=n;i>=1;i--){
            //Stars For First Part
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            //Spances
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }

            //Stars For Second Part
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
