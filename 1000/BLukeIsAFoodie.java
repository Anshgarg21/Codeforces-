import java.util.Scanner;

public class BLukeIsAFoodie {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long n=sc.nextLong();
            long k=sc.nextLong();
            int cnt=0;
            long a=sc.nextLong();
            long l=a-k;
            long u=a+k;
            long b=0;
            for(int i=1;i<n;i++){
                b=sc.nextLong();
                long nl=b-k;
                long nu=b+k;
                if(u<nl || nu<l){
                    cnt++;
                    l=nl;
                    u=nu;
                }
                else{
                    l=Math.max(l,nl);
                    u=Math.min(u,nu);
                }
            }
            System.out.println(cnt);
        }
    }
}