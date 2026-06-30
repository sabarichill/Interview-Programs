public class MissingNumbers {
    public static void main(String[] args) {
        int[] arr = {10, 5, 9, 3, 2, 4};

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min)
                min = arr[i];

            if (arr[i] > max)
                max = arr[i];
        }

        for (int i = min; i <= max; i++) {
            boolean found = false;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found)
                System.out.print(i + " ");
        }
    }
}