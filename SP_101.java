public class SP_101 {

    // // Striver Divide Power in Half
    // public static int Fast_Expo(int a, int x){
    //     int finall = 1;

    //     while(x > 0){
    //         if(x%2 == 1){
    //             finall = finall * a;
    //             x = x-1;
    //         }
    //             x = x/2;
    //             a = a * 2;
    //     }

    //     return finall;
    // }


    //Apna College Convert Power into Binary
    public static int Fast_Expo(int a, int n){
        int ans = 1;

        while (n > 0) {
            if((n & 1) != 0){
                ans = ans * a;
            }

            a = a * a;
            n = n >> 1;
        }
        return ans;
}
            

    public static void main(String[] args) {
        int ans = Fast_Expo(4, 4);
        System.out.println(ans);
    }
}
