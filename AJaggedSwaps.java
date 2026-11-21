import java.util.*;

public class AJaggedSwaps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n=sc.nextInt();
            
            // int arr[]=new int[n];
            // for(int i=0;i<n;i++){
            //     arr[i]=sc.nextInt();
            // }

            // if(arr[0]!=1){
            //     System.out.println("NO");
            // }
            // else{
            //     System.out.println("YES");
            // }

            int first=sc.nextInt();
            for(int i=1;i<n;i++){
                sc.nextInt();
            }

            System.out.println(first==1?"YES":"NO");
        }

        sc.close();
    }
}