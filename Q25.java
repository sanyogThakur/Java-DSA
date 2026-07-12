public class Q25 {
    public static void main(String[] args) {
        int n=9;

        for(int i=1;i<=n;i++){

                if(i%2==1){
                    if(i==1 || i==9){
                        for(int k=1;k<=5;k++){
                            System.out.print("*");
                        }
                    }else{
                        System.out.print("*   *");
                    }
                }
        System.out.println();
        }
    }
}
