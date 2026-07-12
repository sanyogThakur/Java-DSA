// public class Q55 {

//     public static void factorial(int i, int n, int fact){
//         if(i == n){
//             fact *=n;
//             System.out.println("factotial of "+n+" Is :- "+fact);
//             return;
//         }

//         fact *= i;
//         factorial(i+1, n, fact);
//     }
//     public static void main(String[] args) {
        
//         factorial(1, 5, 1);
//     }
// }





//Dide's code
public class Q55 {

    public static int factorial(int n){
        if(n == 1 || n == 0){
            return 1;
        }

        int fac_of_1 = factorial(n-1);
        int finall = fac_of_1 * n;
        return finall;
    }
    public static void main(String[] args) {
        int ans = factorial(5);

        System.out.println(ans);
    }
}