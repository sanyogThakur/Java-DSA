public class SP_205 {

    public static StringBuilder skip(String raw, StringBuilder process){
        if(raw.isEmpty()){
            return process;
        }

        char ch = raw.charAt(0);

        if(ch == 'a'){
            return skip(raw.substring(1), process);
        }else{
            process.append(ch);
            return skip(raw.substring(1), process);
        }
    }

    public static void main(String[] args) {
        String str = "baabbcc";
        System.out.println(skip(str, new StringBuilder("")));
    }
}
