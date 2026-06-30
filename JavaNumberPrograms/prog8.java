import java.util.Scanner;
class prog8
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        while(num>0)
        {
            int digit=num%10;
            if(digit%2==0)
            {
                System.out.println("Even-->"+digit);
            }
            else
            {
                System.out.println("Odd -->"+digit);
            }
            num=num/10;
        }
    }
}

// program to find the even or odd digits present in a given number