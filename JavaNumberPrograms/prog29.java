import java.util.Scanner;
class prog29
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        System.out.println("===== Fibonacci series =====");
        int a = 0, b = 1, c = 0;
        for(int i = 1; i <= num; i++){
            System.out.println(a);
            c = a + b;
            a = b;
            b = c;
        }

    }
}

// program to print fibonacci series upto n terms