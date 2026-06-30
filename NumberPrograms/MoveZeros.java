public class MoveZeros {
    public static void main(String[] args) {
        int[] arr = {1, 0, 3, 0, 5};

        // Type 1 -->
        
        int index = 0;

        // Move non-zero elements to front
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill remaining positions with zeros
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        for (int n : arr) {
            System.out.print(n + " ");
        }


        // Type 2 -->

        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

        for (int n : arr) {
            System.out.print(n + " ");
        }
    }
}