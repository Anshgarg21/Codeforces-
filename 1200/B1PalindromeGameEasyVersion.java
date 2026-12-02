import java.util.Scanner;

public class B1PalindromeGameEasyVersion {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            String s=sc.next();
            int cnt=0;
            for(int i=0;i<n;i++){
                if(s.charAt(i)=='0')cnt++;
            }
            if(cnt%2==0 || cnt==1){
                System.out.println("BOB");
            }else{
                System.out.println("ALICE");
            }
        }
    }
}