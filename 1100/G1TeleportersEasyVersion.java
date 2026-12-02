import java.util.*;

public class G1TeleportersEasyVersion {

    public static void main(String[] args) {
        Scanner sc=new  Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long c=sc.nextLong();
            long arr[]=new long[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextLong()+i+1;
            }
            Arrays.sort(arr);

            long ans=0;
            for(int i=0;i<n;i++){
                if(c>=arr[i]){
                    c-=arr[i];
                    ans++;
                }
            }
            System.out.println(ans);
        }
    }
}