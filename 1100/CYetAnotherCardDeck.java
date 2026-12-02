import java.util.HashMap;
import java.util.Scanner;

public class CYetAnotherCardDeck {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();

        int color[]=new int[51];
        for(int i=1;i<=n;i++){
            int pos=sc.nextInt();
            if(color[pos]==0){
                color[pos]=i;
            }
        }
        
        for(int j=0;j<q;j++){
            int query=sc.nextInt();
            int ans=color[query];
            for (int i = 1; i <= 50; i++) {
				if (color[i] < ans) {
					color[i]++;
				}
			}
            color[query]=1;
            System.out.print(ans+" ");
        }
        System.out.println();
    }
}