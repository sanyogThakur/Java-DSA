//Make a menu driven program. The user can enter 2 numbers, either 1 or 0. 
// If the user enters 1 then keep taking input from the user for a student’s marks(out of 100). 
// If they enter 0 then stop.
// If he/ she scores :
// Marks >=90 -> print “This is Good”
// 89 >= Marks >= 60 -> print “This is also Good”
// 59 >= Marks >= 0 -> print “This is Good as well”
// 	Because marks don’t matter but our effort does



import java.util.*;

public class Q8 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int a;
        int marks;

        do {
            System.out.println("Enter Number 1 or 0 :- ");
            a = sc.nextInt();
            if(a==1){
                System.out.println("Enter Your Marks");
                marks = sc.nextInt();

                    if(marks >= 90){
                    System.out.println("This Is So Good");
                    }else if(89>=marks && marks>=60){
                    System.out.println("This Is Also Good");
                    }else if(59>=marks && marks>=0){
                    System.out.println("This Is Good As Well");
                 }
            }

        } while(a==1);

        sc.close();
    }
}
