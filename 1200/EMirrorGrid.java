
import java.util.*;

public class EMirrorGrid {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[][] arr = new int[n][n];

            
            for (int i = 0; i < n; i++) {
                String s = sc.next();
                for (int j = 0; j < n; j++) {
                    arr[i][j] = s.charAt(j) - '0';
                }
            }

            int cnt = 0;

            // can run till i from 0 to n and j from 0 to but its not optimal to compute a grp(of 4 cells) 4 times .
            // so if n==even then i and j both from 0 to n/2 but n can be odd too so i from 0 to (n+1)/2
            for (int i = 0; i < (n + 1) / 2; i++) {
                for (int j = 0; j < n / 2; j++) {

                    int zero = 0;
                    int one = 0;

                    if (arr[i][j] == 0) zero++;
                    else one++;

                    if (arr[j][n - 1 - i] == 0) zero++;
                    else one++;

                    if (arr[n - 1 - i][n - 1 - j] == 0) zero++;
                    else one++;

                    if (arr[n - 1 - j][i] == 0) zero++;
                    else one++;

                    cnt += Math.min(zero, one);
                }
            }

            System.out.println(cnt);
        }

        sc.close();
    }
}
