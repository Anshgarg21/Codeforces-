import java.util.Scanner;

public class CProductOfThreeNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int a = -1, b = -1, c = -1;

            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    a = i;
                    n = n / i;
                    break;
                }

            }

            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0 && i != a) {
                    b = i;
                    n = n / i;
                    break;
                }

            }

            c = n;
            if (a == -1 || b == -1 || c == 1 || a == c || b == c) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
                System.out.println(a + " " + b + " " + c);
            }
        }
    }
}


//another way same logic 
// import java.util.*;

// public class Main {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         int t = scanner.nextInt();

//         while (t-- > 0) {
//             int n = scanner.nextInt();
//             List<Integer> factors = new ArrayList<>();

//             for (int i = 2; i * i <= n; i++) {
//                 if (n % i != 0)
//                     continue;

//                 factors.add(i);
//                 n /= i;

//                 if (factors.size() == 2)
//                     break;
//             }

//             if (n == 1 || factors.size() < 2 ||
//                 n == factors.get(0) || n == factors.get(1)) {

//                 System.out.println("NO");

//             } else {
//                 System.out.println("YES");
//                 System.out.println(factors.get(0) + " " + factors.get(1) + " " + n);
//             }
//         }

//         scanner.close();
//     }
// }