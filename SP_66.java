public class SP_66 {
    public static void main(String[] args) {
        StringBuilder vowels = new StringBuilder("Aeiou");
        int n = vowels.length();
        int count = 0;

        for(int i=0;i<n;i++){
            if(vowels.charAt(i) == 'a'){
                count++;
            }
            else if(vowels.charAt(i) == 'e'){
                count++;
            }
            else if(vowels.charAt(i) == 'i'){
                count++;
            }
            else if(vowels.charAt(i) == 'o'){
                count++;
            }
            else if(vowels.charAt(i) == 'u'){
                count++;
            }
        }

        System.out.println(count);
    }
}
