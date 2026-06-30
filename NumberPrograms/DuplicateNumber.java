import java.util.Arrays;

public class DuplicateNumber {
    public static void main(String[] args) {
    int[] arr = {1,5,5,5,7,7,9,10,10,10};
    frequencyCount(arr);
}
    public static void frequencyCount(int[] arr){
        int[] res = new int[arr.length];
        int j =0;
        for ( int i=0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                System.out.println(arr[i]);  
                res[j++]=arr[i];
            }
        }     
        System.out.println(arr[arr.length-1]);
        System.out.println(Arrays.toString(res));

        int[] res1 = new int[j];
        for(int i=0;i<j;i++){
            res1[i]=res[i];
        }

        System.out.println(Arrays.toString(res1));
    }
}


