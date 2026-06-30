import java.util.Scanner;
class prog20
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();
        System.out.print("Enter the second number : ");
        int b = sc.nextInt();
        System.out.println("Before swapping : ");
        System.out.println("a--> "+a);
        System.out.println("b--> "+b);
        int temp=0;
        temp=a;
        a=b;
        b=temp;
        System.out.println("After swapping : ");
        System.out.println("a--> "+a);
        System.out.println("b--> "+b);
    }
}

// program to swap two numbers using third variable