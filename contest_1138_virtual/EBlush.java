import java.util.*;
public class EBlush {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int a=sc.nextInt();
            int x=sc.nextInt();
            int k=sc.nextInt();

            long sunny=a+x;
            long aurbey=1;
            long val=1;
            long window=1;
            while(aurbey<sunny){
                sunny+=x;
                aurbey+=2*val;
            }

            System.out.println(a+x*window*(k+1));
        }
    }
}