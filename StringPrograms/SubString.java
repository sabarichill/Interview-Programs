public class SubString {
    public static void main(String[] args) {
        String str = "mississiippi";

        for(int i=0;i<str.length()-3;i++){
            String newStr ="";
            for(int j=0+i;j<4+i;j++){
             newStr += str.charAt(j);
            }

            String rev = "";
            for(int n = newStr.length()-1; n>=0; n--){
            rev = rev + newStr.charAt(n);          

            if(newStr.equalsIgnoreCase(rev))
            System.out.println(newStr);

            
           
            }   
            
            int b = newStr.length()-1;
            boolean bool = false;

            for (int k=0;k<newStr.length();k++){
                if(newStr.charAt(k) == newStr.charAt(b)){
                    b--;
                    bool = true;
                    if(k>=b)
                        break;
                } else {
                    bool = false;
                    break;
                }
            }

            if(bool)
                System.out.println("palindrome --> " + newStr);

        }
    }
    
}
