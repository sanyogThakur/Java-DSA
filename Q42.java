import java.util.*;

public class Q42 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Row Number :-");
        int row = sc.nextInt();
        System.out.println("Enter Column Number :-");
        int col = sc.nextInt();

        int[][] matrix = new int[row][col];

        System.out.println("Enter "+row*col+" Elements :-");

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                matrix[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                System.out.print(matrix[j][i]+" ");
            }
            System.out.println();
        }

        sc.close();
    }
}
