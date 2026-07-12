import java.util.*;

public class Q41 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Rows");
        int row = sc.nextInt();
        System.out.println("Enter Columns");
        int col = sc.nextInt();

        int[][] matrix = new int[row][col];

        System.out.println("Enter " + row*col + " elements :");

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                matrix[i][j] = sc.nextInt();
            }

            System.out.println();
        }

        int rowst = 0;
        int colst = 0;
        int rowend = row - 1;
        int colend = col - 1;

    while (rowst <= rowend && colst <= colend) {

        // Left To Right
        for(int i=colst;i<=colend;i++){
            System.out.print(matrix[rowst][i]+" ");
        }
        rowst++;

        // Top To Bottom
        for(int i=rowst;i<=rowend;i++){
            System.out.print(matrix[i][colend]+" ");
        }
        colend--;

        // Right To Left

        if(rowst <= rowend){
            for(int i=colend;i>=colst;i--){
                System.out.print(matrix[rowend][i]+" ");
            }
            rowend--;
        }

        // Bottom To Top

        if(colst <= colend){
            for(int i=rowend;i>=rowst;i--){
                System.out.print(matrix[i][colst]+" ");
            }
            colst++;
        }
    }


        sc.close();
    }
}
