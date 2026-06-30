import java.util.ArrayList;

public class NegativeOneSide {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(-2);
        list.add(3);
        list.add(-4);
        list.add(5);
        list.add(-6);

        ArrayList<Integer> result = new ArrayList<>();

        for (int num : list) {
            if (num < 0)
                result.add(num);
        }

        for (int num : list) {
            if (num >= 0)
                result.add(num);
        }

        System.out.println(result);
    }
}