import java.util.Scanner;

public class IntegerReplacement391 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        long n = sc.nextLong();

        int count = 0;

        while (n != 1) {

            if (n % 2 == 0) {
                n = n / 2;
            }

            else if (n == 3 || n % 4 == 1) {
                n = n - 1;
            }

            else {
                n = n + 1;
            }

            count++;
        }

        System.out.println("Minimum operations: " + count);
    }
}
