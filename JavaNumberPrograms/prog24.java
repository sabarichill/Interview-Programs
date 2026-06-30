import java.util.Scanner;
class prog24
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int temp=num;
        int digit=0,sum=0;
        while(num>0)
        {
            digit=num%10;
            int fact = 1;
            for(int i = 1; i <= digit; i++)
            {
                fact *= i;
            }
            sum+=fact;
            num=num/10;
        }
        if(sum==temp)
        {
            System.out.println(temp+" is a strong number");
        }
        else
        {
            System.out.println(temp+" is not a strong number");
        }
    }
}

// program to check whether a number is strong number or not