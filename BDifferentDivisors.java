import java.util.*;

public class BDifferentDivisors {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            long d = sc.nextLong();

            long a = 1;
            long b = d + 1;
            long c = b+d;

            long lcm = b * c / gcd(b, c) ;

            System.out.println(lcm);
        }
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}