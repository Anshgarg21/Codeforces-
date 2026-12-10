import java.util.*;

public class AJourneyPlanning {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        HashMap<Integer, Long> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int diff = arr[i] - (i + 1);
            map.put(diff, map.getOrDefault(diff, 0L) + arr[i]);
        }

        long ans = 0;

        for (long sum : map.values()) {
            ans = Math.max(ans, sum);
        }

        System.out.println(ans);

    }
}
