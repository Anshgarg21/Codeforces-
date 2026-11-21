import java.util.Scanner;

public class AAddAndDivide {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    
    while(t-->0){
        long a=sc.nextLong();
        long b=sc.nextLong();

        int cnt=0;

        if(b==1){
            cnt++;
            b++;
        }
        while(a>0){
            if(a==b){
                cnt+=2;
                break;
            }
            cnt++;
            a=a/b;
        }
        System.out.println(cnt);
    }
   }
}