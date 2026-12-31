import java.util.*;

public class DShockingArrangement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        Random rnd = new Random();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // shuffle to avoid anti-quicksort tests
            for (int i = n - 1; i > 0; i--) {
                int j = rnd.nextInt(i + 1);
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }

            // Ye array ko randomly shuffle kar raha hai (Fisher-Yates shuffle), taaki sort karne se pehle elements ka order random ho jaye.
            // Zarurat kyun: Java mein int[] par Arrays.sort() dual-pivot quicksort use karta hai. Ye usually O(n log n) hota hai, 
            // lekin kuch specially banaye gaye inputs par O(n²) tak slow ho sakta hai. Codeforces par log hacks mein aise hi 
            // "anti-quicksort" tests daalte hain, jisse TLE aa jata hai. Shuffle karne ke baad input ka original order matter
            // nahi karta.
            // Is se answer ki correctness par koi farak nahi padta, kyunki turant baad sort ho hi raha hai.
            // Ye sirf TLE se bachne ki safety hai.

            Arrays.sort(arr);

            long range = (long) arr[n - 1] - arr[0];
            if (range == 0) {
                out.append("No\n");
                continue;
            }

            out.append("Yes\n");
            long sum = 0;
            int l = 0, r = n - 1;
            for (int i = 0; i < n; i++) {
                int x;
                if (sum + arr[r] < range) {
                    x = arr[r--];
                } else {
                    x = arr[l++];
                }
                sum += x;
                out.append(x).append(' ');
            }
            out.append('\n');
        }
        System.out.print(out);
    }
}