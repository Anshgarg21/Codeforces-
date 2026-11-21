import java.util.Arrays;
import java.util.Scanner;

public class B250ThousandTonsOfTnt {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long arr[]=new long[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextLong();
            }

            long[] pre=new long[n];
            pre[0]=arr[0];
            for(int i=1;i<n;i++){
                pre[i]+=arr[i]+pre[i-1];
            }
            
            long ans=0;
            for(int k=1;k<=n/2;k++){
               if(n%k==0){
                long mini=pre[k-1];
                long maxi=pre[k-1];

                for(int i=2*k-1;i<n;i+=k){
                    mini=Math.min(mini,pre[i]-pre[i-k]);
                    maxi=Math.max(maxi, pre[i]-pre[i-k]);
                }
                ans=Math.max(ans,maxi-mini);
               }
            }

            System.out.println(ans);
        }
    }
}