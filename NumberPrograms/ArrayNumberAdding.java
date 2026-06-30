import java.util.Arrays;

public class ArrayNumberAdding {

    // Test Cases

    // input : {1,2,3}   output : {1,2,4}
    // input : {1,2,9}   output : {1,3,0}
    // input : {1,9,9}   output : {2,0,0}
    // input : {9,9,9}   output : {1,0,0,0}

    public static void main(String[] args) {
        
        int[] arr = {4,9,9,9,9};

        System.out.println(Arrays.toString(Result(arr)));

    }

    public static int[] Result(int[] arr) {

         for(int i=arr.length-1; i>=0; i--){

            if(arr[i] < 9){
                arr[i]+=1;
                return arr;
            }else{
                arr[i]=0;
                
            }
        }

        int[] tem = new int[arr.length+1];
        tem[0]=1;
        return tem;
        
    }
    
}
