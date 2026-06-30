public class IdentifyStringNum {
    public static void main(String[] args) {
        String str = "hi 11111 hello 2222 from 333 world 44 hahaha 5 ";

        String newStr = "";
        int sum = 0;

        String[] words = str.split(" ");
        for (String word : words) {
            if(Character.isDigit(word.charAt(0))) {
                sum += Integer.valueOf(word);
        } else {
                newStr += word + " ";
        }
    }

    System.out.println("Sum of numbers: " + sum);
    System.out.println("New string: " + newStr);
}
    
}

// we can use mannual code to check a character is a number or not instead of using Character.isDigit() method

// char ch = '7';
// if (ch >= '0' && ch <= '9') {
//     System.out.println("Digit");
// } else {
//     System.out.println("Not a digit");
// }
