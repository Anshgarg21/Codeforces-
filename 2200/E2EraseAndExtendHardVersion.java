import java.util.Scanner;

public class E2EraseAndExtendHardVersion {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        String s = sc.next();

        int len = 1;
        for (int i = 1; i < n; i++) {
            char a = s.charAt(i);
            char b = s.charAt(i % len);
            if (a > b) break;
            if (a < b) len = i + 1;
        }

        StringBuilder sb = new StringBuilder(k);
        for (int i = 0; i < k; i++) {
            sb.append(s.charAt(i % len));
        }
        System.out.println(sb);
    }
}