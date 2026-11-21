import java.util.Scanner;

public class ARedVersusBlue {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();

    while(t-->0){
        int n=sc.nextInt();
        int r=sc.nextInt();
        int b=sc.nextInt();

        int grp=r/(b+1);
        int ext=r%(b+1);

        StringBuilder ans=new StringBuilder();

        for(int i=0;i<=b;i++){
            for (int j = 0; j < grp; j++) {
                ans.append('R');
            }
            
            if(i<ext){
                ans.append('R');
            }

            if (i<b) {
             ans.append('B');   
            }
        }

        for(int i=0;i<n;i++){
            System.out.print(ans.charAt(i));
        }
        System.out.println();
    }
    sc.close();
   }
}