import java.util.*;
public class BTape{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int k=sc.nextInt();

        int arr[]=new int[n-1];
        int a=sc.nextInt();
        for(int i=1;i<n;i++){
            int b=sc.nextInt();
            arr[i-1]=b-a;
            a=b;
        }
        Arrays.sort(arr);
        
        int ans=0;
    
        for(int i=0;i<n-k;i++){
          ans+=arr[i];
        }

        System.out.println(ans+k);
    }
}