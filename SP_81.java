public class SP_81 {
    public static int fibo(int n){
        if(n == 0 || n == 1){
            return n;
        }

        int fibo_n_m_1 = fibo(n - 1);
        int fibo_n_m_2 = fibo(n - 2);
        int fibona = fibo_n_m_1 + fibo_n_m_2;
        return fibona;
    }
    public static void main(String[] args) {
        System.out.println(fibo(4));
    }
}
