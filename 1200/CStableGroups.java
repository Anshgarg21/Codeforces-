import java.util.*;
public class CStableGroups {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long k=sc.nextLong();
        long x=sc.nextLong();

        long arr[]=new long[n];
        
        arr[0]=sc.nextLong();
        for(int i=1;i<n;i++){
            arr[i]=sc.nextLong();
        }

        Arrays.sort(arr);

        List<Long> list=new ArrayList<>();

        for(int i=1;i<n;i++){
            long diff=arr[i]-arr[i-1];
            if(diff>x){
                list.add(diff);
            }
        }
        
        Collections.sort(list);

        int m=list.size();
        int cnt=m+1;
        for(int i=0;i<m;i++){
           long d=list.get(i);
           long need=(d-1)/x;

           if(need<=k){
            k-=need;
            cnt--;
           }else{
            break;
           }
        }
        System.out.println(cnt);
    }
}