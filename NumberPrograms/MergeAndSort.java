public class MergeAndSort {
    public static void main(String[] args) {
        int[] arr1 = {5, 1, 3};
        int[] arr2 = {2, 6, 4};

        int[] arr3 = new int[arr1.length + arr2.length];

        int k = 0;

        for (int n : arr1)
            arr3[k++] = n;

        for (int n : arr2)
            arr3[k++] = n;

        for (int i = 0; i < arr3.length - 1; i++) {
            for (int j = i + 1; j < arr3.length; j++) {
                if (arr3[i] > arr3[j]) {
                    int temp = arr3[i];
                    arr3[i] = arr3[j];
                    arr3[j] = temp;
                }
            }
        }

        for (int n : arr3)
            System.out.print(n + " ");
    }
}