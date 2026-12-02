import java.util.Scanner;

public class CChatBan {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long k=sc.nextLong();
            long x=sc.nextLong();
            long low=1,high=2*k-1,ans=2*k-1;

            while(low<=high){
                long mid=low+(high-low)/2;
                long sum=0;
                if(mid<=k){
                    sum=mid*(mid+1)/2;
                }
                else{
                    sum=k*(k+1)/2 + k*(k-1)/2- (2*k-1-mid)*(2*k-mid)/2;
                }

                if(sum>=x){
                   ans=mid;
                   high=mid-1;
                }else {
                    low=mid+1;
                }    
            }

            System.out.println(ans);
        }
    }
}