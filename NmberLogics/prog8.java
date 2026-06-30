

public class prog8 {
    public static void main(String[] args) {
        int a = 1;
        int b = 100;

        for (int i=a ; i<=b; i++) {
            
                if(prime(i)){
                    System.out.println(i);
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
