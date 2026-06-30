import java.util.ArrayList;

public class MoveZerosToBeginning {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(0);
        list.add(2);
        list.add(0);
        list.add(3);
        list.add(4);

        ArrayList<Integer> result = new ArrayList<>();

        int zeroCount = 0;

        for (int num : list) {
            if (num == 0)
                zeroCount++;
        }

        for (int i = 0; i < zeroCount; i++) {
            result.add(0);
        }

        for (int num : list) {
            if (num != 0)
                result.add(num);
        }

        System.out.println(result);
    }
}