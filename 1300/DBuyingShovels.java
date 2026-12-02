import java.util.Scanner;

public class DBuyingShovels {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();

            long maxi = Integer.MIN_VALUE;
            for (int i = 1; i * i <= n; i++) {
                if (n % i == 0) {
                    if (n / i <= k) {
                        maxi = Math.max(maxi, n / i);
                    }
                    if (n / (n / i) <= k) {
                        maxi = Math.max(maxi, n / (n / i));

                    }
                }
            }

            System.out.println(n/maxi);
        }
    }
}