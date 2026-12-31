import java.util.Scanner;

public class CountGoodNumbers1922 {
    tatic long MOD = 1000000007;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        long n = sc.nextLong();

        long even = (n + 1) / 2;
        long odd = n / 2;

        long ans = (power(5, even) * power(4, odd)) % MOD;

        System.out.println(ans);
    }

    static long power(long a, long b) {

        long result = 1;

        while (b > 0) {

            if (b % 2 == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b = b / 2;
        }

        return result;
    }
}
