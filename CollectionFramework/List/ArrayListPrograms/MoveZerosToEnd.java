import java.util.ArrayList;

public class MoveZerosToEnd {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(0);
        list.add(2);
        list.add(0);
        list.add(3);
        list.add(0);
        list.add(4);

        ArrayList<Integer> result = new ArrayList<>();

        int zeroCount = 0;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) != 0) {
                result.add(list.get(i));
            } else {
                zeroCount++;
            }
        }

        for (int i = 0; i < zeroCount; i++) {
            result.add(0);
        }

        System.out.println(result);
    }
}