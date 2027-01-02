import java.util.Scanner;

public class BShuffle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int x=sc.nextInt();
            int k=sc.nextInt();
            int p1=x,p2=x;
            for(int i=0;i<k;i++){
               int l=sc.nextInt();
               int r=sc.nextInt();
               if(l<=p2 && r>=p1){
                p1=Math.min(p1,l);
                p2=Math.max(p2,r);
               }
            }
            System.out.println(p2 - p1 + 1);
        }
    }
}