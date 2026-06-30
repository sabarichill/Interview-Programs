import java.util.Scanner;
class prog26
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        String res = "Not a Duck number";
        while(num>0)
        {
            int digit = num%10;
            if(digit==0)
            {
                res="Duck number";
                break;
            }
            num/=10;
        }
        System.out.println(res);
    }
}

// program to check whether a number is duck number or not