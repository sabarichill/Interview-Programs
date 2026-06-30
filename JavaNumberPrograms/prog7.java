import java.util.Scanner;
class prog7
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int count=0;
        while(num>0)
        {
            num=num/10;
            count++;
        }
        System.out.println("Number of digits in the given number is : "+count);
    }
}

// program to find the number of digits in a given number