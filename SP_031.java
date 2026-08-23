public class SP_31 {
    public static void main(String[] args) {
        int n=4;

        //upper Part
        for(int i=1;i<=n;i++){
            //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            //oppsite spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            //oppsite stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            
            System.out.println();
        }

        //Revers Part
        for(int i=n;i>=1;i--){
            //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            //oppsite spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            //oppsite stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
}
