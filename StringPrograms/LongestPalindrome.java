public class LongestPalindrome {
    public static void main(String[] args) {
        String str = "bananas";

        String longest = "";

        for(int i = 0; i < str.length(); i++) {
            String sub = "";

            for(int j = i; j < str.length(); j++) {
                sub += str.charAt(j);

                String rev = "";
                for(int k = sub.length() - 1; k >= 0; k--) {
                    rev += sub.charAt(k);
                }

                if(sub.equals(rev) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }

        System.out.println("Longest Palindrome = " + longest);
    }
}