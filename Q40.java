import java.util.*;

public class Q40 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Row :- ");
        int row = sc.nextInt();
        System.out.println("Enter Column :- ");
        int cols = sc.nextInt();

        int[][] Num = new int[row][cols];

        System.out.println("Enter Your Values Of Array :- ");
        for(int i=0;i<row;i++){
            for(int j=0;j<cols;j++){
                Num[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        System.out.println("Enter A Value To Match :- ");
        int x = sc.nextInt();

        for(int k=0;k<row;k++){
            for(int l=0;l<cols;l++){
                if(x == Num[k][l]){
                    System.out.println("The Given Number By You "+x+" Is Match At Index ("+k+","+l+")");
                }
            }
        }

        sc.close();
    }
}
