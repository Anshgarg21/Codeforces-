import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class DCandyBoxEasyVersion {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] freq = new int[n + 1];

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                freq[x]++;
            }

            Arrays.sort(freq);

            int ans = 0;
            int last = Integer.MAX_VALUE;

            for(int i=n;i>=1;i--){
                int take=Math.min(last-1, freq[i]);
                if(take<=0) break;
                ans+=take;
                last=take;
            }

            System.out.println(ans);
        }
    }
}