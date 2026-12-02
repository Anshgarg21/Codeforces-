import java.util.Scanner;

public class BSwapAndDelete {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            
            int zero=0;
            int one=0;
            String s=sc.next();
            int n=s.length();
            for(int i=0;i<n;i++){
                if(s.charAt(i)=='1')one++;
                else zero++;
            }

            int i=0;
            while(i<n){
                if(s.charAt(i)=='1' && zero>0) zero--;
                else if(s.charAt(i)=='0' && one>0) one--;
                else break;
                i++;
            }
            
            System.out.println(s.length()-i);
        }
    }
}