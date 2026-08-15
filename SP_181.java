public class SP_181 {

    public static void Celebrity_M1(int a[][], int n){
        int know[] = new int[n];
        int dontknow[] = new int[n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(a[i][j] == 1){
                    know[j]++;
                }else{
                    dontknow[i]++;
                }
            }
        }

        for(int i=0;i<n;i++){
            if(know[i] == n-1 && dontknow[i] == n){
                System.out.println(i);
                break;
            }
        }
    }

    public static int Celebrity_M2(int a[][], int n){
        int top = 0;
        int down = n-1;

        while(top<=down){
            if(a[top][down] == 1){
                top++;
            }else{
                down--;
            }
        }

        //Row Check & Column Check
        for(int i=0;i<a.length;i++){
            if(top == i){
                continue;
            }
            if(a[top][i] != 0 || a[i][top] != 1){
                return -1;
            }
        }
        return top;
    }

    public static void main(String[] args){

        int matrix[][] = {{0,1,1,0},{0,0,0,0},{0,1,0,0},{1,1,0,0}};
        System.out.println(Celebrity_M2(matrix, 4));

    }
}
