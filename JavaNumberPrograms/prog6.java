import java.util.Scanner;
class prog6
{
    public static void m1(int a)
    {
        int res = a / 10;
        System.out.println("Quotient of the number is : "+res);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        m1(num);
    }
}

// program to find the quotient of a number / reducing the number by single digit using one method ( m1 )