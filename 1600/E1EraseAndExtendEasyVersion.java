import java.util.Arrays;
import java.util.Scanner;

public class E1EraseAndExtendEasyVersion {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        String s=sc.next();
        char[] a=new char[k];
        Arrays.fill(a,'z');
        String ans=new String(a);

        for(int i=1;i<=n;i++){
            String t=s.substring(0,i);
            while(t.length()<k) t=t+t;
            t=t.substring(0,k);
            if(t.compareTo(ans)<0) ans=t;
        }
        System.out.println(ans);
    }
}