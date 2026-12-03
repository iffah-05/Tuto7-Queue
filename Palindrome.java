
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        sc.nextLine();

        for (int t = 0; t < T; t++) {
            String input = sc.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < input.length(); i++) {
                char ch = Character.toLowerCase(input.charAt(i));

                if (Character.isLetterOrDigit(ch)) {
                    stack.push(ch);
                    queue.add(ch);
                }
            }

            boolean palindrome = true;

            while (!stack.isEmpty()) {
                if (!stack.pop().equals(queue.remove())) {
                    palindrome = false;
                    break;
                }
            }

            if (palindrome) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }

        sc.close();
    }
}
