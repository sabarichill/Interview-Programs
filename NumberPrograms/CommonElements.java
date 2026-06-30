public class CommonElements {
    public static void main(String[] args) {

        /// we can use this program also for 'Intersection'

        // if the array has no duplicate values

        int[] arr1 = {1, 2, 3};
        int[] arr2 = {2, 3, 4};

        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    break;
                }

            }
        }


        // // if the array has duplicate values

        // int[] arr1 = {1, 2, 3};
        // int[] arr2 = {2, 3, 4};

        String printed = "";

        for (int i = 0; i < arr1.length; i++) {

            boolean found = false;

            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }

            if (found && printed.indexOf(String.valueOf(arr1[i])) == -1) {
                System.out.print(arr1[i] + " ");
                printed += arr1[i];
            }
        }
    }
}