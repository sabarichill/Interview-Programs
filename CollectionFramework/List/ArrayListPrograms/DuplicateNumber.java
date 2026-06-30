import java.util.ArrayList;

public class DuplicateNumber {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(2);
        list.add(4);
        list.add(1);

        System.out.print("Duplicate Numbers: ");

        for (int i = 0; i < list.size(); i++) {

            boolean duplicate = false;

            for (int j = i + 1; j < list.size(); j++) {

                if (list.get(i).equals(list.get(j))) {
                    duplicate = true;
                    break;
                }
            }

            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (list.get(i).equals(list.get(k))) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (duplicate && !alreadyPrinted) {
                System.out.print(list.get(i) + " ");
            }
        }
    }
}