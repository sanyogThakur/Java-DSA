public class SP_92 {
    // public static void naming(String a[], String no, int n,String main_name){
    //     if(n == no.length()){
    //         System.out.println(main_name);
    //         return;
    //     }
    //     int idx = no.charAt(n) - '0';
    //     naming(a, no, n+1, main_name + a[idx]+" ");
    // }

    public static void naming(int n ,String a[]){
        if(n == 0){
            return;
        }
        naming(n/10, a);
        int last_digit = n%10;
        System.out.print(a[last_digit]+" ");
    }
    public static void main(String[] args) {

        String array[] = {"zero","one","two","three","four","five","six","seven","eight","nine"};
        int no = 2019;

        // naming(array, no, 0, new String(""));
        naming(no,array);
    }
}
