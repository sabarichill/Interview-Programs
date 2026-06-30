
public class prog6 {
    public static void main(String[] args) {

        int num = 12214;
        int last = num % 10;
        int sumx = 0;   
        num = num/10;

        while(num > 9){
            int mid = num % 10;
            num = num / 10;
            sumx+=mid;
        }
        int sump = last+num;

        if(sumx==sump){
            System.out.println("xylem");
        }else{
            System.out.println("phloem");
        }

    }
    
}
