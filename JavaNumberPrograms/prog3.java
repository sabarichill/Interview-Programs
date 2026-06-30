import java.util.Scanner;
class prog3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int lastDigit = num % 10;
        System.out.println("Last digit of the number is : "+lastDigit);
    }
}

// program to find the last digit or remainder of a number