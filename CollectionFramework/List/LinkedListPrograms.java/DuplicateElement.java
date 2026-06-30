import java.util.LinkedList;

public class DuplicateElement {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
        list.add(10);

        for (int i = 0; i < list.size(); i++) {

            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (list.get(i).equals(list.get(k))) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted) {
                continue;
            }

            for (int j = i + 1; j < list.size(); j++) {

                if (list.get(i).equals(list.get(j))) {
                    System.out.println("Duplicate = " + list.get(i));
                    break;
                }
            }
        }
    }
}