import java.util.Scanner;

class StringCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter The String : ");
        String str = sc.nextLine();

        stringCounting(str);
        sc.close();
    }

    public static void stringCounting(String str) {

        int[] arr = new int[256];

        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            arr[ch]++;
        }

        for(int i = 0; i < 256; i++) {
            if(arr[i] > 0) {
                System.out.println((char)i + " --> " + arr[i]);
            }
        }
        main(null);


//       String str = "hello";
// boolean[] visited = new boolean[str.length()];

// for (int i = 0; i < str.length(); i++) {

//     if (visited[i])
//         continue;

//     int count = 1;

//     for (int j = i + 1; j < str.length(); j++) {
//         if (str.charAt(i) == str.charAt(j)) {
//             count++;
//             visited[j] = true;
//         }
//     }

//     System.out.println(str.charAt(i) + " -> " + count);
// }
        
        
    }
}