import java.util.Arrays;
import java.util.Scanner;

public class BDivanAndANewProject {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int n=sc.nextInt();
            long arr[][]=new long[n][2];
            for(int i=0;i<n;i++){
                arr[i][0]=sc.nextLong();
                arr[i][1]=i;
            }
            Arrays.sort(arr,(a,b) -> Long.compare(a[0], b[0]));

            long[] ans=new long[n+1];
            ans[0]=0;
            
            int c1=1;
            int c2=-1;
            int cnt=1;
            boolean flag=true;
            long sum=0;
            for(int i=n-1;i>=0;i--){
                sum+=arr[i][0]*cnt;
                if(flag){
                     ans[(int)arr[i][1]+1]=c1++;
                     flag=false;
                }else{
                    ans[(int) arr[i][1]+1]=c2--;
                    flag=true;
                    cnt++;
                }
            }
            System.out.println(sum*2);
            for(int i=0;i<n+1;i++){
                System.out.print(ans[i]+" ");
            }
            System.out.println();
        }    
    }
}