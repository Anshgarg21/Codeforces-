import java.util.*;
public class EBuildingAnAquarium {
    static long check(long h,long[] arr,int n,long water){
        long ans=0;
        for(int i=0;i<n;i++){
            if(arr[i]<h){
                ans+=(h-arr[i]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long water=sc.nextLong();
            long arr[]=new long[n];

            long max=0;
            for(int i=0;i<n;i++){
                arr[i]=sc.nextLong();
                max=Math.max(max, arr[i]);
            }
            
            boolean flag=true;
            long low=1;
            long high=max+water;
            long ans=0;
            while(low<=high){
                long mid=(low+high)/2;
                long value=check(mid,arr,n,water);

                if(value>water){
                    high=mid-1;
                }else if(value<water){
                    low=mid+1;
                    ans=mid;
                }else{
                    System.out.println(mid);
                    flag=false;
                    break;
                }
            }

            if(flag){
                System.out.println(ans);
            }
        }
    }
}