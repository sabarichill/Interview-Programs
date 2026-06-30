public class RemoveDuplicate {
    public static void main(String[] args) {
        String str = "programming";
        String res = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            boolean found = false;

            for (int j = 0; j < res.length(); j++) {
                if (res.charAt(j) == ch) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                res += ch;
            }
        }

        System.out.println(res);
    }
}