import java.util.Scanner;
import java.util.Stack;

public class DecodeString394 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter encoded string:");
        String s = sc.nextLine();

        Stack<Integer> numStack = new Stack<>();
        Stack<String> strStack = new Stack<>();

        StringBuilder current = new StringBuilder();
        int num = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if (ch == '[') {
                numStack.push(num);
                strStack.push(current.toString());

                num = 0;
                current = new StringBuilder();
            }

            else if (ch == ']') {
                int count = numStack.pop();
                String previous = strStack.pop();

                StringBuilder temp = new StringBuilder(previous);

                for (int j = 0; j < count; j++) {
                    temp.append(current);
                }

                current = temp;
            }

            else {
                current.append(ch);
            }
        }

        System.out.println("Decoded string: " + current);
    }
}
