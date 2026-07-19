import java.util.Scanner;
import java.util.Stack;

public class task4 {


    private static void insertAtBottom(Stack<Integer> stack, int element) {

        if (stack.isEmpty()) {
            stack.push(element);
            return;
        }


        int top = stack.pop();


        insertAtBottom(stack, element);


        stack.push(top);
    }


    private static void reverseStack(Stack<Integer> stack) {

        if (stack.isEmpty()) {
            return;
        }


        int top = stack.pop();


        reverseStack(stack);


        insertAtBottom(stack, top);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        //  строку чисел ( "9 1 3 5 7")
        if (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] tokens = line.trim().split("\\s+");
            for (String token : tokens) {
                if (!token.isEmpty()) {
                    stack.push(Integer.parseInt(token));
                }
            }
        }


        reverseStack(stack);


        printStack(stack);

        scanner.close();
    }


    private static void printStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }
        int top = stack.pop();
        printStack(stack);
        System.out.print(top + " ");
    }
}