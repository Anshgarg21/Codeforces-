import java.util.*;

public class CBooksOnAShelf {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            ArrayList<Integer> left = new ArrayList<>();
            ArrayList<Integer> right = new ArrayList<>();
            int cnt = 0;

            int i = 0;

            while (i < n) {
                left.add(a[i]);
                cnt++;
                i++;
                if (i < n && a[i] == a[i - 1]) {
                    cnt++;
                }
                while (i < n && a[i] == a[i - 1]) {
                    right.add(a[i]);
                    i++;
                }
            }

            System.out.println(cnt);

            for (int x : left) {
                System.out.print(x + " ");
            }
            for (int idx = right.size() - 1; idx >= 0; idx--) {
                System.out.print(right.get(idx) + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}

// import java.util.*;

// public class CBooksOnAShelf {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int t = sc.nextInt();

//         while (t-- > 0) {

//             int n = sc.nextInt();

//             int[] a = new int[n];

//             for (int i = 0; i < n; i++) {
//                 a[i] = sc.nextInt();
//             }

//             Arrays.sort(a);

//             ArrayList<Integer> left = new ArrayList<>();
//             ArrayList<Integer> right = new ArrayList<>();
//             ArrayList<Integer> extra = new ArrayList<>();

//             int i = 0;

//             while (i < n) {

//                 int j = i;

//                 while (j < n && a[j] == a[i]) {
//                     j++;
//                 }

//                 int count = j - i;

//                 // 1st copy -> visible from left
//                 left.add(a[i]);

//                 // 2nd copy -> visible from right
//                 if (count >= 2) {
//                     right.add(a[i]);
//                 }

//                 // Remaining copies -> middle, not visible
//                 for (int k = 2; k < count; k++) {
//                     extra.add(a[i]);
//                 }

//                 i = j;
//             }

//             int ans = left.size() + right.size();

//             System.out.println(ans);

//             // Left increasing
//             for (int x : left) {
//                 System.out.print(x + " ");
//             }

//             // Extra duplicates in middle
//             for (int x : extra) {
//                 System.out.print(x + " ");
//             }

//             // Right decreasing
//             for (int k = right.size() - 1; k >= 0; k--) {
//                 System.out.print(right.get(k) + " ");
//             }

//             System.out.println();
//         }

//         sc.close();
//     }
// }