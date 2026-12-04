import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class CBerlandRegional {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            ArrayList<ArrayList<Integer>> list=new ArrayList<>();

            int u[]=new int[n];
            for(int i=0;i<n;i++){
                u[i]=sc.nextInt();
                list.add(new ArrayList<>());
            }
            list.add(new ArrayList<>());
            
            for(int i=0;i<n;i++){
                int a=sc.nextInt();
                list.get(u[i]).add(a);
            }
            
            long[] ans=new long[n+1];
            for(int i=1;i<=n;i++){
               ArrayList<Integer> ad=list.get(i);
               int size=ad.size();
               if(size==0) continue;

               long pre[]=new long[size+1];
               ad.sort(Collections.reverseOrder());
               
               for(int j=1;j<=size;j++){
                  pre[j]=pre[j-1]+ad.get(j-1);
               }

               for(int k=1;k<=size;k++){
                ans[k]+=pre[size-(size%k)];
               }
            }

            for(int i=1;i<=n;i++){
                System.out.print(ans[i]+" ");
            }
            System.out.println();
        }
    }
}