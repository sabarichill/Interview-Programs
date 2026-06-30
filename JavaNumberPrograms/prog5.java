import java.util.Scanner;
class prog5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int res = num / 10;
        System.out.println("Quotient of the number is : "+res);
    }
}

// program to find the quotient of a number / reducing the number by single digit