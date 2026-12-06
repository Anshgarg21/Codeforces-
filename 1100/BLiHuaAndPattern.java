import java.io.*;
import java.util.*;

public class BLiHuaAndPattern {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            int[][] arr = new int[n][n];

            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++) {
                    arr[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            int cnt = 0;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    //you can also avoid counting the same pair twice
                    // if(i>n-i-1 || (i==n-i-1 && j>=n-j-1)) continue;
                    // in cse of n==odd Because the middle element is paired with itself after 180° rotation. 
                    // It will always be equal to itself, so there's no need to check it.
                    

                    if (arr[i][j] != arr[n-i-1][n-j-1]) {
                        cnt++;
                    }
                }
            }
            cnt=cnt/2;
            if (cnt > k) {
                System.out.println("NO");
            }
            else if (n % 2 == 0 && (k-cnt) % 2 != 0) {
                System.out.println("NO");
            }
            else {
                System.out.println("YES");
            }
        }
    }
}
