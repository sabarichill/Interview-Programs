public class DuplicateNumber2 {
    public static void main(String[] args) {
        int[] arr = {1,5,5,5,7,7,9,10,10,10};
        //int[] res = new int[arr.length];
        arr[0] = arr[0];
        int j =0;
        for ( int i=1;i<arr.length;i++){
            if(arr[i]!=arr[j]){
               j++;
               arr[j]=arr[i];
            }
        }  
        for(int i=0;i<=j;i++)
        System.out.print(arr[i]+" ");   
    }
    
}

// Removing duplicate element from an array without creating new array