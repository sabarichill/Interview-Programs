import java.util.ArrayList;

public class RemoveDuplicates {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(4);

        ArrayList<Integer> unique = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {

            if (!unique.contains(list.get(i))) {
                unique.add(list.get(i));
            }
        }

        System.out.println(unique);
    }
}