import java.util.Arrays;
import java.util.Scanner;

public class G1SubsequenceAdditionEasyVersion {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long sum=1;
            int c[]=new int[n];
            for(int i=0;i<n;i++){
               c[i]=sc.nextInt();
            }
            Arrays.sort(c);
            if(c[0]!=1){
                System.out.println("NO");
                continue;
            }
            boolean flag=true;
            for(int i=1;i<n;i++){
                if(c[i]>sum){
                    System.out.println("NO");
                    flag=false;
                    break;
                }
                sum+=c[i];
            }
            if(flag)System.out.println("YES");
        }
    }
}