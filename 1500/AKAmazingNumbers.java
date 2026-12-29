import java.io.*;
import java.util.*;

public class AKAmazingNumbers {

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int nextInt() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return Integer.parseInt(st.nextToken());
        }
    }

    public static void main(String[] args) throws Exception {

        FastReader sc = new FastReader();
        StringBuilder out = new StringBuilder();

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            ArrayList<Integer>[] pos = new ArrayList[n + 1];

            for (int i = 1; i <= n; i++) {

                int v = sc.nextInt();

                if (pos[v] == null) {
                    pos[v] = new ArrayList<>();
                }

                pos[v].add(i);
            }

            int[] ans = new int[n];
            Arrays.fill(ans, -1);

            for (int i = 1; i <= n; i++) {

                if (pos[i] == null) {
                    continue;
                }

                // Gap before first occurrence
                int mx = pos[i].get(0);

                // Gap between consecutive occurrences
                for (int j = 1; j < pos[i].size(); j++) {

                    int gap = pos[i].get(j) - pos[i].get(j - 1);

                    mx = Math.max(mx, gap);
                }

                // Gap after last occurrence
                mx = Math.max(
                    mx,
                    n - pos[i].get(pos[i].size() - 1) + 1
                );

                // i is answer for every k >= mx
                for (int j = mx; j <= n; j++) {

                    if (ans[j - 1] != -1) {
                        break;
                    }

                    ans[j - 1] = i;
                }
            }

            for (int i = 0; i < n; i++) {
                out.append(ans[i]).append(" ");
            }

            out.append("\n");
        }

        System.out.print(out);
    }
}