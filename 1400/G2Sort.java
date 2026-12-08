import java.util.*;

public class G2Sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int cnt = 0;
            int size=0;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] < 2 * arr[i + 1]) {
                    size++;
                }else{
                    size=0;
                }
                if (size >= k) {
                    cnt++;
                }
            }
            System.out.println(cnt);
        }
    }
}