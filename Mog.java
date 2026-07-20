import java.util.Scanner;
import java.util.Stack;

public class Mog {

    // Returns the length of the longest valid parentheses substring
    public static int longestValidParentheses(String str) {

        Stack<Integer> indexStack = new Stack<>();
        indexStack.push(-1); // Starting point for length calculation

        int longest = 0;

        for (int i = 0; i < str.length(); i++) {

            char current = str.charAt(i);

            if (current == '(') {
                // Store the index of every opening bracket
                indexStack.push(i);
            } else {
                // Match the current closing bracket
                indexStack.pop();

                if (indexStack.isEmpty()) {
                    // No matching opening bracket
                    indexStack.push(i);
                } else {
                    // Calculate the current valid substring length
                    int currentLength = i - indexStack.peek();

                    if (currentLength > longest) {
                        longest = currentLength;
                    }
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String parentheses = input.nextLine();

        int answer = longestValidParentheses(parentheses);

        System.out.println(answer);

        input.close();
    }
}