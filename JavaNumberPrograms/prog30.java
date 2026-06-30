public class prog30 {
    public static void main(String[] args) {

        int num = 153;
        int temp = num;
        int count = 0;
        int sum = 0;

        while(temp > 0){
            count++;
            temp /= 10;
        }

        temp = num;

        while(temp > 0){
            int rem = temp % 10;
            sum += Math.pow(rem, count);
            temp /= 10;
        }

        System.out.println(sum == num ? "Armstrong" : "Not Armstrong");
    }
}

// program to check whether the given number is Armstrong or not