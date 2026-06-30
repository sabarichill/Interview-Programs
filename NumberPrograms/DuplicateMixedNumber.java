import java.util.Arrays;

public class DuplicateMixedNumber {
    public static void main(String[] args) {
        int[] arr = {1,25,1,25,7,15,7,37,5,19,100,12};
        frequencyCount(arr);
    }

    static void frequencyCount(int[] arr) {
        boolean[] visited = new boolean[arr.length];
        int[] unique = new int[arr.length];
        int n=0;

        for (int i = 0; i < arr.length; i++) {

            if (visited[i])
                continue;

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " -> " + count);
            unique[n++] = arr[i];
            
        }
        System.out.println(Arrays.toString(unique));
    }
}