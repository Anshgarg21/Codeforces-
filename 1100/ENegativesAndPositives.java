import java.util.Scanner;

public class ENegativesAndPositives {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int a[]=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }

            long mini=Long.MAX_VALUE;
            int cnt=0;
            long sum=0;
            for(int i=0;i<n;i++){
                if(a[i]<0){
                    cnt++;
                }
                mini=Math.min(mini, Math.abs(a[i]));
                sum+=Math.abs(a[i]);
            }

            if(cnt % 2==0){
                System.out.println(sum);
            }else{
                System.out.println(sum-2*mini);
            }
        }
    }
}