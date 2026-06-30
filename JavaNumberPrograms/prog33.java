
public class prog33 {
    public static void main(String[] args) {

        int num = 18;
        int temp = num;
        int sum = 0;

        while(temp > 0){
            sum += temp % 10;
            temp /= 10;
        }

        System.out.println(num % sum == 0 ?
                "Harshad" : "Not Harshad");
    }
}

// program to check whether a number is harshad or not