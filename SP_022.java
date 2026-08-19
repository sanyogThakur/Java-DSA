public class SP_22 {
    public static void main(String[] args) {
        int n=10;
        boolean a = true;

        System.out.println("Prime Number Range from 1 to "+n);
        System.out.println("2");
        for(int i=3;i<=n;i++){
            for(int j=2;j<=i-1;j++){
                if(i%j==0){
                    a = false;
                    break;
                }else{
                    a =true;
                    break;
                }
            }
            if(a){
                System.out.println(i);
            }else{
                continue;
            }
        }
    }
}
