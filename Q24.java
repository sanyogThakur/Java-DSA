public class Q24 {
    public static void main(String[] args) {
        // int n=5;
        
        // for(int i=1;i<=n;i++){
        //     if(i==1){
        //         for(int j=1;j<=1;j++){
        //             System.out.print("*");
        //         }
        //          //spaces
        //         for(int j=1;j<=2*(n-i);j++){
        //             System.out.print(" ");
        //         }

        //         for(int j=1;j<=1;j++){
        //             System.out.print("*");
        //         }
        //     }else{
        //             if(i==2){
        //                 System.out.print("**");

        //                 for(int k=1;k<=2*(n-i);k++){
        //                 System.out.print(" ");
        //                 }

        //                 System.out.print("**");
        //             }else{
        //                     System.out.print("*");
                            
        //                     for(int k=1;k<=i-2;k++){
        //                         System.out.print(" ");
        //                 }
        //                     System.out.print("*");
                            
        //                     //Main Spaces
        //                     for(int k=1;k<=2*(n-i);k++){
        //                         System.out.print(" ");
        //                 }
        //                     System.out.print("*");
                            
        //                     for(int k=1;k<=i-2;k++){
        //                         System.out.print(" ");
        //                 }
        //                     System.out.print("*");
        //             }
        //     }
        //     System.out.println();
        // }

        // //Reverse Part

        // for(int i=n;i>=1;i--){
        //     if(i==1){
        //         for(int j=1;j<=1;j++){
        //             System.out.print("*");
        //         }
        //          //spaces
        //         for(int j=1;j<=2*(n-i);j++){
        //             System.out.print(" ");
        //         }

        //         for(int j=1;j<=1;j++){
        //             System.out.print("*");
        //         }
        //     }else{
        //             if(i==2){
        //                 System.out.print("**");

        //                 for(int k=1;k<=2*(n-i);k++){
        //                 System.out.print(" ");
        //                 }

        //                 System.out.print("**");
        //             }else{
        //                     System.out.print("*");
                            
        //                     for(int k=1;k<=i-2;k++){
        //                         System.out.print(" ");
        //                 }
        //                     System.out.print("*");
                            
        //                     //Main Spaces
        //                     for(int k=1;k<=2*(n-i);k++){
        //                         System.out.print(" ");
        //                 }
        //                     System.out.print("*");
                            
        //                     for(int k=1;k<=i-2;k++){
        //                         System.out.print(" ");
        //                 }
        //                     System.out.print("*");
        //             }
        //     }
        //     System.out.println();
        // }
        





        //Efficient Code
        
        int n = 5;

        for(int i=1;i<=n;i++){

            //Right Part
            for(int j=1;j<=i;j++){
                if(j==1 || j==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            //spaces Part
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }

            //Left Part 
            for(int l=1;l<=i;l++){
                if(l==1 || l==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }



        //Revers Code



        for(int i=5;i>=1;i--){

            //Right Part
            for(int j=1;j<=i;j++){
                if(j==1 || j==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            //spaces Part
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }

            //Left Part 
            for(int l=1;l<=i;l++){
                if(l==1 || l==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
