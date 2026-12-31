import java.util.ArrayList;
import java.util.Scanner;

public class CircularGame1823 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of friends:");
        int n = sc.nextInt();

        System.out.println("Enter k value:");
        int k = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            list.add(i);
        }

        int index = 0;

        while (list.size() > 1) {

            index = (index + k - 1) % list.size();

            list.remove(index);
        }

        System.out.println("Winner is: " + list.get(0));
    }
}
