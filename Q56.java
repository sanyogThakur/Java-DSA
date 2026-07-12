public class Q56 {

    public static void print_fibo(int a, int b, int n){
        if(n==0){
            return;
    }
        int c=a+b;
        System.out.println(a);
        a=b;
        b=c;
        print_fibo(a, b, n-1);
    }
    public static void main(String[] args) {
        print_fibo(0, 1, 7);

    }
}
