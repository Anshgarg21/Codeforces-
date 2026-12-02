import java.util.*;
public class BFunWithEvenSubarrays {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
           
            int i=n-1;
            int cnt=0;
            while(i>=0 && arr[i]==arr[n-1]) i--;
            if(i==-1){
                System.out.println(0);
                continue;
            }
            while(i>=0){
                i-=(n-i-1);
                while(i>=0 && arr[i]==arr[n-1]) i--;
                cnt++;
            }
            System.out.println(cnt);
        }
    }
}