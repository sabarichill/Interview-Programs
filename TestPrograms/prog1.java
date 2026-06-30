import java.util.Arrays;

public class prog1 {
    public static void main(String[] args) {
        int[] arr = {0,1,0,3,12};
        func(arr);
    }

    public static void func(int[] arr){
        int[] res = new int[arr.length];
        int j=0;

        for (int i=0;i<arr.length;i++){
            if(arr[i]>0)
                res[j++]=arr[i];
        }

        System.out.println(Arrays.toString(res));
    }
    
}
