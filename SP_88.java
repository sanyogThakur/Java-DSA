public class SP_88 {

    public static void remove_Dulipcate(int idx, String main_name, StringBuilder modify_string, boolean map[]){

        if(idx == main_name.length()){
            System.out.println(modify_string);
            return;
        }

        char current = main_name.charAt(idx);

        if(map[current - 'a'] == true){
            remove_Dulipcate(idx+1, main_name, modify_string, map);
        }else{
            map[current-'a'] = true;
            remove_Dulipcate(idx+1, main_name, modify_string.append(current), map);
        }
    }
    public static void main(String[] args) {
        String main_name = "apnacollege";
        
        remove_Dulipcate(0, main_name, new StringBuilder(""), new boolean[26]);
    }
}
