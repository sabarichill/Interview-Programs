import java.util.ArrayList;

public class AlternatePositiveNegative {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(-2);
        list.add(3);
        list.add(-4);
        list.add(5);
        list.add(-6);

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for (int num : list) {
            if (num >= 0)
                pos.add(num);
            else
                neg.add(num);
        }

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;

        while (i < pos.size() && i < neg.size()) {
            result.add(pos.get(i));
            result.add(neg.get(i));
            i++;
        }

        System.out.println(result);
    }
}