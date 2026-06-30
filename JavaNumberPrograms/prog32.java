// Type 1 -->

// public class prog32 {
//     public static void main(String[] args) {

//         int num = 135;
//         String str = String.valueOf(num);

//         int sum = 0;

//         for(int i = 0; i < str.length(); i++){
//             int digit = str.charAt(i) - '0';
//             sum += Math.pow(digit, i + 1);
//         }

//         System.out.println(sum == num ? "Disarium" : "Not Disarium");
//     }
// }



// Type 2 -->

public class prog32 {
    public static void main(String[] args) {
        int num = 135;
        int temp = num;
        int count = 0;

        while(temp > 0){
            count++;
            temp /= 10;
        }

        temp=num;
        int sum =0;

        while(temp>0){
            int digit = temp % 10;
            sum+=Math.pow(digit,count);
            temp /= 10;
            count--;
        }
         System.out.println(sum == num ? "Disarium" : "Not Disarium");
    }
    
}


// program to check if a number is disarium or not