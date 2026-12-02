import java.util.*;

public class CDoraAndSearch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int l = 0;
            int r = n - 1;

            int min = 1;
            int max = n;
            while (l < r) {

                if (arr[l] == min || arr[l] == max) {
                    if (arr[l] == max)
                        max--;
                    if (arr[l] == min)
                        min++;
                    l++;
                } else if (arr[r] == min || arr[r] == max) {
                    if (arr[r] == min)
                        min++;
                    if (arr[r] == max)
                        max--;
                    r--;
                } else {
                    break;
                }
            }

            if (l < r)
                System.out.println((l + 1) + " " + (r + 1));
            else
                System.out.println(-1);
        }
    }
}