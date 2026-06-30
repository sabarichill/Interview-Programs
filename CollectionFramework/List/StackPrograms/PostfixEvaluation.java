import java.util.Stack;

public class PostfixEvaluation {
    public static void main(String[] args) {

        String exp = "23*54*+9-";

        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            if(Character.isDigit(ch)) {
                stack.push(ch - '0');
            }
            else {

                int b = stack.pop();
                int a = stack.pop();

                switch(ch) {

                    case '+':
                        stack.push(a + b);
                        break;

                    case '-':
                        stack.push(a - b);
                        break;

                    case '*':
                        stack.push(a * b);
                        break;

                    case '/':
                        stack.push(a / b);
                        break;
                }
            }
        }

        System.out.println("Result = " + stack.pop());
    }
}