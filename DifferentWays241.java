import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DifferentWays241 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter expression:");
        String s = sc.nextLine();

        List<Integer> result = solve(s);

        System.out.println(result);
    }

    static List<Integer> solve(String s) {

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == '+' || ch == '-' || ch == '*') {

                List<Integer> left = solve(s.substring(0, i));
                List<Integer> right = solve(s.substring(i + 1));

                for (int a : left) {
                    for (int b : right) {

                        if (ch == '+') {
                            list.add(a + b);
                        }

                        else if (ch == '-') {
                            list.add(a - b);
                        }

                        else {
                            list.add(a * b);
                        }
                    }
                }
            }
        }

        if (list.isEmpty()) {
            list.add(Integer.parseInt(s));
        }

        return list;
    }
}
