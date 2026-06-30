
// import java.util.Scanner;

public class NumberCount {
    public static void main(String[] args) {

    //   Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter a number : ");
    //     int num = sc.nextInt();

    //     numberCounting(num);
    // }

    // public static void numberCounting(int num) {
        
    //     String numString = String.valueOf(num);
    //     int length = numString.length();
    //     int[] arr = new int[length];

    //     for(int i=0;i<length;i++){
    //         arr[i] = numString.charAt(i) - '0';
    //     }

    //     for(int i=0;i<arr.length;i++){
    //          int count = 0;
    //         for(int j=0;j<arr.length;j++){
    //             if(arr[i]==arr[j]){
    //                 count++;
    //             }
    //     }
    //     System.out.println(arr[i] +" --> "+count);
    // }

    int[] arr = {1,5,5,5,7,7,9,10,10,10};
    frequencyCount(arr);
}
    public static void frequencyCount(int[] arr){
        int count = 1;
        for ( int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                count++;                           
            } else{
                if(count==1)
                System.out.println(arr[i]+" --> "+count);
                count = 1;
            }
        }     
        if(count==1)
        System.out.println(arr[arr.length-1]+" --> "+count);
    }
}