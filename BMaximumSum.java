import java.util.*;

public class BMaximumSum {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long k=sc.nextLong();
            
            long sum=0;
            long arr[]=new long[n];
            for(int i=0;i<n;i++){
               arr[i]=sc.nextLong();
               sum+=arr[i];
            }

            Arrays.sort(arr);
            int l1=0;
            int l2=1;
            int max=n-1;
            for(int i=0;i<k;i++){
                if(arr[l1]+arr[l2]<arr[max]){
                    sum=sum-arr[l1]-arr[l2];
                    l1+=2;
                    l2+=2;
                }
                else{
                    sum-=arr[max--];
                }
            }
            System.out.println(sum);
        }
    }
}