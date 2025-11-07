import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            int n = scanner.nextInt();

            // نجد أكبر m بحيث m * x + y ≤ n
            int m = (n - y) / x;
            int k = m * x + y;

            System.out.println(k);
        }

        scanner.close();
    }
}