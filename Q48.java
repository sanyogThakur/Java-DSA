import java.util.*;
public class Q48 {

public static void DecimalToBinary(int x){
    String Final ="";
    String Revers ="";
     
    while (x>0) {
        int rem = x%2;
        Final+=rem;
        x = x/2;
    }
    
    for(int i=(Final.length())-1;i>=0;i--){
        Revers += Final.charAt(i);
    }
    System.out.println("The Binary Is :- "+Revers);
}

public static void BinaryToDecimal(int x){
    int sum = 0;
    int digit;

    int i=0;
do {
    digit = x%10;
    digit = digit*(int)Math.pow(2, i);
    sum += digit;
    x = x/10;
    i++;
} while (x>0);

System.out.println(sum);
    
}
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        System.out.println("Which Formmat You Want to Convert (Binary/Decimal)");
        String Formmat = sc.nextLine();

        int number = 0;

        if(Formmat.equalsIgnoreCase("Binary")){
            System.out.println("Enter a Binary number :-");
            number = sc.nextInt();
            BinaryToDecimal(number);
        }else{
            System.out.println("Enter a Decimal number :-");
            number = sc.nextInt();
            DecimalToBinary(number);
        }

        sc.close();

    }
}
