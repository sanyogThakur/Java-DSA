public class SP_55{

    public static void spiral_matrix(int a[][]){
        int rowstart = 0;
        int rowend = a.length-1;
        int colstart = 0;
        int colend = a[0].length-1;

        while (rowstart <= rowend && colstart <=colend) {
            
            //top
            for(int i=colstart;i<=colend;i++){
                System.out.print(a[rowstart][i]);
            }

            System.out.print(" ");

            //right
            for(int i=rowstart+1;i<=rowend;i++){
                System.out.print(a[i][colend]);
            }
            System.out.print(" ");

            //bottom 
            for(int i=colend-1;i>=colstart;i--){
                System.out.print(a[rowend][i]);
            }
            System.out.print(" ");

            //left
            for(int i=rowend-1;i>=rowstart+1;i--){
                System.out.print(a[i][colstart]);
            }
            System.out.print(" ");

            rowstart++;
            colend--;
            rowend--;
            colstart++;
        }

    }

    public static void main(String[] args) {
        int Matrix[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};

        spiral_matrix(Matrix);
    }
}
