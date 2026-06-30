import java.util.Scanner;
class prog31
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the starting number : ");
        int start = sc.nextInt();
        System.out.print("Enter the ending number : ");
        int end = sc.nextInt();
        for(int i=start;i<=end;i++)
        {
            if(isprime(i))
            {
                System.out.println(i);
            }
        }
        sc.close();
    }
    public static boolean isprime(int n)
    {
        int count=0;
        if(n==0||n==1)
        {
            System.out.println("neither prime nor composite");
        }
        else
        {
            for(int i=1;i<=n;i++)
            {
                if(n%i==0)
                {
                    count++;
                }
            }
        }
        if(count==2)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

// print all the prime numbers between the given range

