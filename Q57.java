public class Q57{
    public static int poww(int x, int y){
        if(y==0){
            return 1;
        }
        if(x==0){
            return 0;
        }

        //even number
        if(y%2==0){
            return poww(x, y/2) * poww(x, y/2);
        }else{ //odd number
            return poww(x, y/2) * poww(x, y/2) * x;
        }
    }

    public static void main(String[] args) {
        int Ans = poww(2, 5);
        System.out.println(Ans);
    }
}
