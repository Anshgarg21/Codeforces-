import java.util.*;
public class BLunaticNeverContent {
    private static long gcd(long a, long b) {
		if (b == 0) return a;
		return gcd(b, a % b);
	}

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long[] arr=new long[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextLong();
            }
            
            long ans=0;
            for(int i=0;i<=n/2;i++){
              ans=gcd(ans, Math.abs(arr[i]-arr[n-i-1]));
            }
            System.out.println(ans);
        }
    }
}