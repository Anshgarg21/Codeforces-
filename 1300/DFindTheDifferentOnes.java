import java.util.*;

public class DFindTheDifferentOnes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            int[] previousDifferent = new int[n];
            Arrays.fill(previousDifferent, -1);

            int prv = -1;

            for (int i = 1; i < n; i++) {
                if (a[i] != a[i - 1])
                    prv = i - 1;

                previousDifferent[i] = prv;
            }

            int q = scanner.nextInt();

            while (q-- > 0) {
                int l = scanner.nextInt();
                int r = scanner.nextInt();

                if (previousDifferent[r - 1] >= l - 1) {
                    System.out.println(r + " " + (previousDifferent[r - 1] + 1));
                } else {
                    System.out.println("-1 -1");
                }
            }

            System.out.println();
        }

        scanner.close();
    }
}