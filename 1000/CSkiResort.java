import java.util.Scanner;

public class CSkiResort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long k=sc.nextLong();
            long q=sc.nextLong();
            
            long ans=0;
            long cnt=0;
            for(int i=0;i<n;i++){
               int temp=sc.nextInt();
               if(temp<=q)cnt++;
               else{
                if(cnt>=k){
                    long x=cnt-k+1;
                    ans+=(x*(x+1)/2);
                }
                cnt=0;
               }
            }
            if(cnt>=k){
                long x=cnt-k+1;
                ans+=(x*(x+1)/2);
            }

            System.out.println(ans);
        }
    }
}
