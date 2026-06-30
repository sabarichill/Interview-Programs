public import java.util.ArrayList;

public class MoveDuplicatesToEnd {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(4);

        ArrayList<Integer> unique = new ArrayList<>();
        ArrayList<Integer> duplicate = new ArrayList<>();

        for (int num : list) {

            if (!unique.contains(num))
                unique.add(num);
            else
                duplicate.add(num);
        }

        unique.addAll(duplicate);

        System.out.println(unique);
    }
} {
    
}
