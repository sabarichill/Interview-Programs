import java.util.Stack;

public class DecimalToBinary {
    public static void main(String[] args) {

        int num = 10;

        Stack<Integer> stack = new Stack<>();

        while(num > 0) {
            stack.push(num % 2);
            num = num / 2;
        }

        while(!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
    }
}