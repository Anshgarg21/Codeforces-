import java.util.*;
public class CGoodArray {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int count[]=new int[1000001];
        long pre=0;

        for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
           pre+=arr[i];
           count[arr[i]]++;
        }

        ArrayList<Integer> ans=new ArrayList<>();

        for(int i=0;i<n;i++){
            long sum=pre-arr[i];
            count[arr[i]]--;

            if(sum%2==0 && (sum/2<=1000000) && count[(int)sum/2]!=0){
                ans.add(i+1);
            }
            count[arr[i]]++;
        }

        int m=ans.size();
        System.out.println(m);
        for(int i=0;i<m;i++){
            System.out.print(ans.get(i)+" ");
        }
        
    }
}