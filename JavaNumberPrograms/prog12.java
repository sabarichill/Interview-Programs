import java.util.Scanner;
class prog12
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int Osum=0,Oprod=1,Esum=0,Eprod=1;
        while(num>0)
        {
            int digit=num%10;
            if(digit%2==0)
            {
                Esum+=digit;
                Eprod*=digit;
            }
            else
            {
                Osum+=digit;
                Oprod*=digit;
            }
            num/=10;
        }
        System.out.println("Sum of Even numbers : "+Esum);
        System.out.println("Product of Even Numbers  : "+Eprod);
        System.out.println("Sum of Odd numbers : "+Osum);
        System.out.println("Product of Odd Numbers  : "+Oprod);

        sc.close();
    }
}

// program to find sum and product of even and odd digits of a number