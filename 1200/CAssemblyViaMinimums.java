import java.util.*;
public class CAssemblyViaMinimums {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int x=n*(n-1)/2;
            int arr[]=new int[x];
            for(int i=0;i<x;i++){
                arr[i]=sc.nextInt();
            }
            Arrays.sort(arr);
            
            int idx=0;
            for(int i=0;i<n-1;i++){
              System.out.print(arr[idx]+" ");
              idx+=n-1-i;
            }   
            
            System.out.println(arr[x-1]);
        }
    }
}