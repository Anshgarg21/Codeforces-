import java.util.Arrays;
import java.util.Scanner;

public class ACountingOrders {
    static final long MOD = 1000000007;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int a[] = new int[n];
            int b[] = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }

            Arrays.sort(a);
            Arrays.sort(b);

            long ans = 1;

            for (int i = n - 1; i >= 0; i--) {

                // Number of elements in a greater than b[i]
                int count = n - upperBound(a, b[i]);

                // Some of them are already used
                int ways = count - (n - 1 - i);

                // optiMAL
                // if (ways <= 0) {
                // ans = 0;
                // break;
                // }

                ans = (ans * Math.max(ways, 0L)) % MOD;
            }

            System.out.println(ans);
        }
    }

    static int upperBound(int[] a, int x) {

        int low = 0;
        int high = a.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (a[mid] <= x) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

}