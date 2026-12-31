import java.util.Scanner;

public class Grammer779 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        System.out.println("Enter k:");
        int k = sc.nextInt();

        System.out.println(findSymbol(n, k));
    }

    static int findSymbol(int n, int k) {

        if (n == 1) {
            return 0;
        }

        int mid = (int) Math.pow(2, n - 2);

        if (k <= mid) {
            return findSymbol(n - 1, k);
        } else {
            return 1 - findSymbol(n - 1, k - mid);
        }
    }
}
