import java.util.Scanner;
class prog15
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int sum = 0;
        int prod = 1;
        for(int i = 1; i <= num; i++)
        {
            if(num % i == 0)
            {
                sum += i;
                prod *= i;
            }
        }
        System.out.println("The sum of factors "+ sum);
        System.out.println("The product of factors "+ prod);
    }
}

// program to find the sum and product of factors of a number