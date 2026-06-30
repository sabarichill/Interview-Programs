import java.util.Scanner;
class prog11
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int n=0,odd=0,even=0;
        while(num>0)
        {
            n = num%10;
            if(n%2==0)
            {
                even++;
            }
            else
            {
                odd++;
            }
        num = num/10;

        }
        System.out.println("Number of even digits : "+even);
        System.out.println("Number of odd digits : "+odd);
    }
}

// program to count the number of even and odd digits in a number
