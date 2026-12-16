import java.util.*;

public class ADoremySPaint3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            HashMap<Integer, Integer> map = new HashMap<>();

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                map.put(x, map.getOrDefault(x, 0) + 1);
            }

            if (map.size() == 1) {
                System.out.println("Yes");
            }
            else if (map.size() >= 3) {
                System.out.println("No");
            }
            else {

                int freq1 = 0;
                int freq2 = 0;

                for (int freq : map.values()) {
                    if (freq1 == 0)
                        freq1 = freq;
                    else
                        freq2 = freq;
                }

                if (Math.abs(freq1 - freq2) <= 1)
                    System.out.println("Yes");
                else
                    System.out.println("No");
            }
        }
    }
}