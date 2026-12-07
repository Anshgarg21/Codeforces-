import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BBalancedTunnel {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int[] a=new int[n];
        int[] b=new int[n];
        int[] c=new int[n];
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
           a[i]=sc.nextInt();
           map.put(a[i],i);
        }
        for(int i=0;i<n;i++){
           b[i]=sc.nextInt();
           c[map.get(b[i])]=i;
        }
        int maxi=0,cnt=0;
        for(int i=0;i<n;i++){
           
           if(maxi>c[i]) cnt++;
            maxi=Math.max(maxi,c[i]);
        }
        System.out.println(cnt);
    }
}