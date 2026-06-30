

public class prog9 {
    public static void main(String[] args) {
        int a = 2;
        int b = 100;
        int n = 2;

        for (int i=a ; i<=b; i++) {
            
                if(prime(i)){
                    if(n%2==0)
                    System.out.println(i);
                    n++;
                }
            }
        }
    

    static boolean prime(int n){
        boolean flag = true;

        for (int i=2;i<=n/2;i++)
        {
            if (n%i==0)
            {
                flag = false;
                break;
            }
        }
        if (flag) {
            return true;
        }else {
            return false;
        }
    }
    
}
