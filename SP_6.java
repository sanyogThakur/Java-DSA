import java.util.*;

public class SP_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number");
        int number = sc.nextInt();

        String result = (number > 0) ? "Postive" : "Negative";
        System.out.println(result);
        sc.close();
    }
}
