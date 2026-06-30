public class PairSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 4, 8, 3, 6};
        int sum = 10;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == sum) {
                    System.out.println(arr[i] + " " + arr[j]);
                }

            }
        }
    }
}