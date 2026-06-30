public class prog13 {
    public static void main(String[] args) {
        int num = 13;
        String bin = "";

        while (num > 0) {
            bin = (num % 2) + bin;
            num /= 2;
        }

        System.out.println(bin);
    



        int binary = 1101;

        int decimal = 0;
        int power = 0;

        while (binary > 0) {
            int digit = binary % 10;
            decimal += digit * (int)Math.pow(2, power);  // remember*
            power++;
            binary /= 10;
        }

        System.out.println(decimal);
    }
}

// 13 % 2 = 1
// 6  % 2 = 0
// 3  % 2 = 1
// 1  % 2 = 1

// Binary = 1101