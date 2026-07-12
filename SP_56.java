public class SP_56 {

    public static int Diagonal_sum(int a[][]){
        int row = a.length;
        int col = a[0].length-1;
        int sum = 0;

        for(int i=0;i<=row;i++){
            for(int j=0;j<=col;j++){
                if(i==j || i+j==row-1){
                    sum += a[i][j];
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int Matrix[][] = {{0,1,2},{3,4,5},{6,7,8}};

        System.out.println(Diagonal_sum(Matrix));
    }
}

