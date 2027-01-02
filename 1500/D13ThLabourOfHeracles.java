import java.util.*;
public class D13ThLabourOfHeracles{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
           int n=sc.nextInt();
           long sum=0;
           int[] w=new int[n];
           for(int i=0;i<n;i++){
            w[i]=sc.nextInt();
            sum+=w[i];
           } 

           int[] edges=new int[n];
           for(int i=0;i<n-1;i++){
             int u=sc.nextInt();
             int v=sc.nextInt();

             edges[u-1]++;
             edges[v-1]++;
           }

           ArrayList<Integer> list=new ArrayList<>();

           for(int i=0;i<n;i++){
            for(int j=1;j<edges[i];j++){
               list.add(w[i]);
            }
           }

           list.sort(Collections.reverseOrder());

           System.out.print(sum);

           for(long x:list){
            sum+=x;
            System.out.print(" "+sum);
           }
           System.out.println();
        }
    }
}