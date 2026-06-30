import java.util.ArrayList;

public class CommonElements {
    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        list2.add(3);
        list2.add(4);
        list2.add(5);
        list2.add(6);
        list2.add(7);

        System.out.print("Common Elements: ");

        for (int i = 0; i < list1.size(); i++) {

            if (list2.contains(list1.get(i))) {
                System.out.print(list1.get(i) + " ");
            }
        }
    }
}