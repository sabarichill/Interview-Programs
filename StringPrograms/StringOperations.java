public class StringOperations {
    public static void main(String[] args) {
        String str = "Love   My Country";
        // splitMethod(str);
        // loopMethod(str);
        // spaceCount(str);
        // wordsCount(str);
        wordTrim(str);

    }

    public static void splitMethod(String str){

        String[] words = str.split(" ");

        // Printing each word with length
        for( String word : words ){
            System.out.print(word+ word.length()+" ");
        }
    }


   public static void loopMethod(String str) {
    int count = 0;

    for(int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);

        if(ch != ' ') {
            System.out.print(ch);
            count++;
        } else if (count > 0){
            System.out.print(count + " ");
            count = 0;
        }
    }

    if (count > 0) {
        System.out.print(count);
        }
    }

    public static void spaceCount(String str){

        int count=0;
        for ( int i=0;i<str.length();i++){
            if (str.charAt(i)==' '){
                count++;
            }
        }
        System.out.println("Number of spaces in the string are "+count);
    }

     public static void wordsCount(String str){
        int count=1;
        for (int i=0;i<str.length()-1;i++){
            if (str.charAt(i)==' ' && str.charAt(i+1)!=' '){
                count++;
            }
        }
        System.out.println("Number of words in the string are "+count);
    }
    public static void wordTrim(String str){
        int start=0;
        int end=str.length()-1;

       while(start<=end && str.charAt(start)==' '){
           start++;
       }

       while(end>=start && str.charAt(end)==' '){
           end--;
       }

       String result ="";

       for(int i=start;i<=end;i++){
           result+=str.charAt(i);
       }

       System.out.println(result);
        
    }
}

    
