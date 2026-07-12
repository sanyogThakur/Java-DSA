public class Q46{
    public static void main(String[] args) {
    
        int a = 0;
        int pos = 1;
        int bitmask = 1<<pos;

        int flipNumber = a ^ bitmask;

        System.out.println(flipNumber);

    }
}