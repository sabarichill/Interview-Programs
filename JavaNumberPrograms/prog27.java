import java.util.Scanner;
class prog27
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int lastDigit = num%10;
        int firstDigit = 0;
        num/=10;
        while(num>9){
            num/=10;
        }
        firstDigit=num;
        int sum = firstDigit+lastDigit;
        System.out.println("Sum of first and last digit is : "+sum);
    }
}

// program to find the sum of first and last digit of a number