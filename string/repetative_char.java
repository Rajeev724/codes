public class repetative_char {
    public static void main(String[] args) {
        String str = "programming";
        String result = "";
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); // current character
            if(result.indexOf(ch) == -1) { // check if character is not already in result
                result += ch; // append unique character to result

            }
        }
        System.out.println(result);
    }
}
