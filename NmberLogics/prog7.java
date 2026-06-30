
public class prog7 {
    public static void main(String[] args) {
        int n = 12345;
        boolean flag = true;

        for (int i=2;i<n/2;i++)
        {
            if (n%i==0)
            {
                flag = false;
                break;
            }
        }

        if(flag)
            System.out.println("It is a Prime number");
        else
            System.out.println("Not a prime number");
    }
    
}
