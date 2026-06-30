public class prog12 {
     public static void main(String[] args) {
        int a = 12, b = 18;

        // Finding HCF

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println("HCF = " + a);

        // Finding LCM

        int x = a, y = b;

        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int hcf = x;
        int lcm = (a * b) / hcf;

        System.out.println("LCM = " + lcm);
    }
}
