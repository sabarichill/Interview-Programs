import java.util.Arrays;

public class ArraySorting {
    public static void main(String[] args) {

        int[] arr = {5, 2, 8, 1, 3};
        int[] arr1 = {5, 2, 8, 1, 3};

        /// Bubble Sorting
        
        // Assending order

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }

            }
        }

        // Desending order

        for (int i = 0; i < arr1.length - 1; i++) {
            for (int j = i + 1; j < arr1.length; j++) {

                if (arr1[i] < arr1[j]) {
                    int temp = arr1[i];
                    arr1[i] = arr1[j];
                    arr1[j] = temp;
                }

            }
        }

        // To fetch the updated array in two ways

        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();

        System.out.println(Arrays.toString(arr1));

        // To find the largest and smallest element in the array

        System.out.println("Largest Element : "+arr[arr.length - 1]);

         System.out.println("Second Largest Element : "+arr[arr.length - 2]);

        System.out.println("Smallest Element : "+arr[0]);

        System.out.println("Second Smallest Element : "+arr[1]);

    }
}