import java.util.ArrayList;

public class EvenOdd {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int num : list) {

            if (num % 2 == 0)
                even.add(num);
            else
                odd.add(num);
        }

        System.out.println("Even : " + even);
        System.out.println("Odd  : " + odd);
    }
}