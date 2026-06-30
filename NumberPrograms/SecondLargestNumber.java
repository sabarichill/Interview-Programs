
public class SecondLargestNumber {
    public static void main(String[] args) {
        int[] arr = {4,2,6,1,5,6,3,7,7,0,3};
        int p = Integer.MIN_VALUE;
        int vp = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > p) {
                vp = p;
                p = arr[i];
            } else if (arr[i] > vp && arr[i]!=p) {
                vp = arr[i];
            }
        }

        System.out.println("Second largest number is : " + vp);
        System.out.println("First largest number is : " + p);
    }
}
