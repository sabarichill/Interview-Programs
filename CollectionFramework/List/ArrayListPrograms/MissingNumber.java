import java.util.ArrayList;

public class MissingNumber {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(5);

        int n = list.size() + 1;

        for (int i = 1; i <= n; i++) {

            if (!list.contains(i)) {
                System.out.println("Missing Number = " + i);
            }
        }
    }
}