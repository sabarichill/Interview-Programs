import java.util.Scanner;
class prog25
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int count=0;
        if(num==0||num==1)
        {
            System.out.println("Neither prime nor composite");
        }
        else
        {
            for(int i=1;i<=num;i++)
            {
                if(num%i==0)
                {
                    count++;
                }
            }
        }
        if(count==2)
        {
            System.out.println("Prime number");
        }
        else
        {
            System.out.println("not a prime number");
        }
    }
}

// program to check whether a number is prime or not
