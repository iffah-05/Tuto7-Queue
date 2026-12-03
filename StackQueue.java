
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class StackQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        sc.nextLine();

        for (int t = 0; t < T; t++) {
            String input = sc.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);

                if (Character.isLetter(ch)) {
                    stack.push(ch);
                }
                else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            System.out.print("[ ");
            for (int i = stack.size() - 1; i >= 0; i--) {
                System.out.print(stack.get(i) + " ");
            }

            System.out.print("] [ ");
            for (char ch : queue) {
                System.out.print(ch + " ");
            }
            System.out.println("]");
        }

        sc.close();
    }
}
