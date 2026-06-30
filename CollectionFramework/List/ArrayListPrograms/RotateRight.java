import java.util.ArrayList;

public class RotateRight {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        int last = list.get(list.size() - 1);

        for (int i = list.size() - 1; i > 0; i--) {
            list.set(i, list.get(i - 1));
        }

        list.set(0, last);

        System.out.println(list);
    }
}