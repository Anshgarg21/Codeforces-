import java.util.*;

public class DFriendsAndTheRestaurant {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            long[] x = new long[n];
            long[] d = new long[n];

            for (int i = 0; i < n; i++) {
                x[i] = sc.nextLong();
            }

            for (int i = 0; i < n; i++) {
                long y = sc.nextLong();
                d[i] = y - x[i];
            }

            Arrays.sort(d);

            int l = 0;
            int r = n - 1;
            int ans = 0;

            while (l < r) {

                if (d[l] + d[r] >= 0) {
                    // weakest negative + strongest positive
                    ans++;
                    l++;
                    r--;
                } else {
                    // strongest positive bhi weakest ko
                    // cover nahi kar paa raha
                    l++;
                }
            }

            System.out.println(ans);
        }
    }
}