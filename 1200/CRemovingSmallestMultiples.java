import java.util.Scanner;

public class CRemovingSmallestMultiples {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            
            long sum=0;
            boolean isremoved[]=new boolean[n+1];
            for(int i=1;i<=n;i++){
                for(int j=i;j<=n;j+=i){
                    if(s.charAt(j-1)=='1') break;
                    if(isremoved[j]) continue;
                    isremoved[j]=true;
                    sum+=i;
                }
              
            }
            System.out.println(sum);
        }
    }
}