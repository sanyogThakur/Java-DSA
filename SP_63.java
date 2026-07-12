public class SP_63 {
    public static void main(String[] args) {
        String fru1 = "apple";
        String fru2 = "banana";
        String fru3 = "mango";

        String largest = fru1;

        if(fru2.compareTo(largest) > 0){
            largest = fru2;
        }
        if(fru3.compareTo(largest) > 0){
            largest = fru3;
        }

        System.out.println(largest);
    }
}
