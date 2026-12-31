import java.util.Scanner;

public class JumpGame1306 {
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter start index:");
        int start = sc.nextInt();

        boolean[] visited = new boolean[n];

        if (check(arr, start, visited)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }

    static boolean check(int[] arr, int i, boolean[] visited) {

        if (i < 0 || i >= arr.length || visited[i]) {
            return false;
        }

        if (arr[i] == 0) {
            return true;
        }

        visited[i] = true;

        boolean left = check(arr, i - arr[i], visited);
        boolean right = check(arr, i + arr[i], visited);

        return left || right;
    }
}
