import java.util.ArrayList;

public class FrequencyCount {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(1);

        for (int i = 0; i < list.size(); i++) {

            int count = 0;
            boolean alreadyCounted = false;

            for (int j = 0; j < i; j++) {
                if (list.get(i).equals(list.get(j))) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {
                for (int k = 0; k < list.size(); k++) {
                    if (list.get(i).equals(list.get(k))) {
                        count++;
                    }
                }

                System.out.println(list.get(i) + " -> " + count);
            }
        }
    }
}