import java.util.ArrayList;

public class Sort012 {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(0);
        list.add(1);
        list.add(2);
        list.add(1);
        list.add(0);
        list.add(0);
        list.add(2);

        int zero = 0;
        int one = 0;
        int two = 0;

        for (int num : list) {

            if (num == 0)
                zero++;
            else if (num == 1)
                one++;
            else
                two++;
        }

        list.clear();

        while (zero-- > 0)
            list.add(0);

        while (one-- > 0)
            list.add(1);

        while (two-- > 0)
            list.add(2);

        System.out.println(list);
    }
}