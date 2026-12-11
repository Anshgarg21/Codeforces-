import java.util.*;
public class BStubbornPen {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            int cnt=0;
            if(s.charAt(0)=='B') cnt++;
            for(int i=1;i<n;i++){
                if(s.charAt(i)==s.charAt(i-1)){
                    cnt++;
                }
            }
            System.out.println(cnt);
        }
    }
}