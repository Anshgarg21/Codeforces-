import java.util.Arrays;
import java.util.Scanner;

public class G1DancesEasyVersion {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();

            long a[]=new long[n];
            long b[]=new long[n];

            a[0]=1;
            for(int i=1;i<=n-1;i++){
              a[i]=sc.nextLong();
            }
            for(int i=0;i<n;i++){
                b[i]=sc.nextLong();
            }

            Arrays.sort(a);
            Arrays.sort(b);

            int cnt=0;
            int j=n-1,k=n-1;
            while(j>=0){
                if(a[j]>=b[k]){
                    j--;
                    cnt++;
                }else{
                    j--;
                    k--;
                }
            }

            System.out.println(cnt);
        }
    }
}
