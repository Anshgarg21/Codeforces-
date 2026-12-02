// import java.util.*;

// public class AStrangeBirthdayParty {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int t = sc.nextInt();
//         while (t-- > 0) {
//             int n = sc.nextInt();
//             int m = sc.nextInt();

//             int k[] = new int[n];
//             for (int i = 0; i < n; i++) {
//                 k[i] = sc.nextInt();
//             }

//             long c[]=new long[m];
//             for(int i=0;i<m;i++){
//                 c[i]=sc.nextLong();
//             }

//             Arrays.sort(k);

//             long sum=0;
//             int ptr=0;
//             for(int i=n-1;i>=0;i--){
//                 if(ptr<m && c[k[i]-1]>c[ptr]){
//                     sum+=c[ptr];
//                     ptr++;
//                 }else{
//                     sum+=c[k[i]-1];
//                 }
//             }

//             System.out.println(sum);
//         }
//     }
// }


// Haan bhai, TLE Scanner ki wajah se aa raha hai, logic ki wajah se nahi. Codeforces mein Scanner comparatively slow hota hai, aur is problem mein input kaafi large ho sakta hai.
// BufferedInputStream wala fast scanner use kar.

import java.io.*;
import java.util.*;

public class AStrangeBirthdayParty {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            String[] nm = br.readLine().split(" ");
            int n = Integer.parseInt(nm[0]);
            int m = Integer.parseInt(nm[1]);

            int[] k = new int[n]; // Present indices for friends
            String[] kStr = br.readLine().split(" ");
            for (int i = 0; i < n; i++) {
                k[i] = Integer.parseInt(kStr[i]);
            }

            int[] c = new int[m]; // Cost of each present
            String[] cStr = br.readLine().split(" ");
            for (int i = 0; i < m; i++) {
                c[i] = Integer.parseInt(cStr[i]);
            }

            Arrays.sort(k); // Sort present indices in ascending order

            long ans = 0;
            int p = 0; // Pointer to track cheapest present
            for (int i = n - 1; i >= 0; i--) {
                if (p < m && c[p] <= c[k[i] - 1]) {
                    ans += c[p];
                    p++;
                } else {
                    ans += c[k[i] - 1];
                }
            }

            out.println(ans);
        }

        out.flush();
    }
}
// Time Complexity (TC): O(n log n + m)
// Space Complexity (SC): O(n + m)