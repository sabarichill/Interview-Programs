public class MinMaxWords {
    public static void main(String[] args) {
        String str = "This is a sample string";
        String[] words = str.split(" ");
        String minWord = words[0];
        String maxWord = words[0];

        for(String word : words){
            if(word.length() < minWord.length()){
                minWord = word;
            }
            if(word.length() > maxWord.length()){
                maxWord = word;
            }
        }
        System.out.println("Min Word: " + minWord);
        System.out.println("Max Word: " + maxWord);
    }
}
