import java.util.Arrays;
import java.util.Scanner;

public class CDivisionAndUnion {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int arr[][] = new int[n][3];
            for (int i = 0; i < n; i++) {
                arr[i][0] = sc.nextInt();
                arr[i][1] = sc.nextInt();
                arr[i][2] = i;
            }
            Arrays.sort(arr, (a, b) -> {
                if (a[0] != b[0]) {
                    return Integer.compare(a[0], b[0]);
                }
                return Integer.compare(a[1], b[1]);
            });

            int ans[] = new int[n];
            ans[arr[0][2]] = 1;
            
            int maxR = arr[0][1];
            int idx = -1;
            for (int i = 1; i < n; i++) {
                if (arr[i][0] > maxR) {
                    idx = i;
                    break;
                }
                ans[arr[i][2]] = 1;
                maxR = Math.max(maxR, arr[i][1]);
            }
            if (idx == -1) {
                System.out.println(-1);
                continue;
            }

            for (int i = idx; i < n; i++) {
                ans[arr[i][2]] = 2;
            }

            for (int i = 0; i < n; i++) {
                System.out.print(ans[i] + " ");
            }
            System.out.println();
        }
    }
}