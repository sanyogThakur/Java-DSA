public class SP_21 {

    public static int Binomial_cofficient(int n, int r){
        int n_fact=1;
        for(int i=2;i<=n;i++){
            n_fact *=i;
        }

        int r_fact=1;
        for(int i=2;i<=r;i++){
            r_fact *=i;
        }

        int n_Minus_r = n-r;
        int n_r_fact =1;
        for(int i=2;i<=n_Minus_r;i++){
            n_r_fact *=i;
        }

        int nCr = n_fact / (r_fact * n_r_fact);
        return nCr;
    }

    public static void main(String[] args) {
        int n=5;
        int r=2;

        int Ans = Binomial_cofficient(n, r);
        System.out.println(Ans);
    }
}
