import java.util.*;
public class BGrapefruitJuice{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int p=sc.nextInt();

            int arr[]=new int[n];
            long pre[]=new long [n];

            
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }


            Arrays.sort(arr);
            pre[0]=arr[0];
            for(int i=1;i<n;i++){
                pre[i]=arr[i]+pre[i-1];
            }
            long joy=0;
            joy+=Math.max((long)p,pre[k-1]);
            for(int i=k;i+k<=n;i+=k){
                joy+=Math.max((long)p,pre[i+k-1]-pre[i-1]);
            }
            joy+=pre[n-1]-pre[n-1-n%k];

            System.out.println(joy);
        }
    }
}