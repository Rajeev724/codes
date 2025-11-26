public class frequency {
    
    public static void main(String[] args) {
        String str = "hello world";
        int[] freq = new int[256]; // ASCII size

        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); // current character
            freq[ch]++;// increment frequency count
        }

        System.out.println("Character frequencies:");
        for(int i = 0; i < freq.length; i++) {
            if(freq[i] > 0) {
                System.out.println((char)i + ": " + freq[i]);
            }
        }
    }
}
