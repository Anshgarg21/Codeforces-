import java.util.Scanner;
import java.util.Arrays;

public class AHelmetsInNightLight {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long pak=sc.nextLong();
            
            long[] a=new long[n];
            long[] b=new long[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextLong();
            }
            for(int i=0;i<n;i++){
                b[i]=sc.nextLong();
            }

            long arr[][]=new long[n][2];
            for(int i=0;i<n;i++){
                arr[i][0]=b[i];
                arr[i][1]=a[i];
            }

            Arrays.sort(arr,(x,y) -> Long.compare(x[0],y[0]));
            
            int i=0;
            int pop=n-1;
            long cost=pak;
            while(i<n && pop>0){
               if(arr[i][0]>=pak){
                break;
               }
               cost+=arr[i][0]*Math.min(arr[i][1],pop);
               pop-=arr[i][1];
               i++;
            }
         if(pop>0){
            cost+=pop*pak;
         }
         System.out.println(cost);
        }
    }
}