import java.util.Scanner;
class prog22
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        for(int i=1;i<=10;i++)
        {
            System.out.println(n+" x "+i+" = "+n*i);
            Thread.sleep(1000);
        }
    }
}

// program to print multiplication table of a number using thread sleep method