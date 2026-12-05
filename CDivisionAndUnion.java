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

            int last1 = -1;
            int last2 = -1;
            boolean possible = true;
            int ans[] = new int[n];
            for (int i = 0; i < n; i++) {
                if (last1 == -1 || last1 < arr[i][0]) {
                    ans[arr[i][2]] = 1;
                    last1 = arr[i][1];
                } else if (last2 == -1 || last2 < arr[i][0]) {
                    ans[arr[i][2]] = 2;
                    last2 = arr[i][1];
                } else {
                    System.out.println("-1");
                    possible = false;
                    break;
                }
            }
            if (possible) {
                for (int i = 0; i < n; i++) {
                    System.out.print(ans[i] + " ");
                }
                System.out.println();
            }
        }
    }
}