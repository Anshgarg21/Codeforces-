import java.util.*;

public class DZeroRemainderArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int arr[] = new int[n];

            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                arr[i] = (k - a % k) % k;
            }

            Arrays.sort(arr);

            long x = 0;
            int it = 0;

            for (int i = 0; i < n; i++) {

                if (arr[i] == 0) {
                    continue;
                }

                if (i > 0 && arr[i] == arr[i - 1]) {
                    it++;
                } else {
                    it = 0;
                }

                x = Math.max(x, (long) arr[i] + (long) it * k);
            }

            System.out.println(x == 0 ? 0 : x + 1);
        }
    }
}