import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class FEatingCandies {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            HashMap<Long,Long> map=new HashMap<>();
            long sum=0;
            int[] arr=new int[n];
            for(long i=0;i<n;i++){
                arr[(int)i]=sc.nextInt();
                sum+=arr[(int)i];
                map.put(sum, i);
            }
            
            sum=0;
            long maxi=0;
            for(int i=n-1;i>=0;i--){
                sum+=arr[i];
                if(map.containsKey(sum)){
                    long val=map.get(sum);
                    if(val<i) maxi=Math.max(maxi, n-i+val+1);
                }
            }

            System.out.println(maxi);
        }
    }
}

// import java.util.HashMap;
// import java.util.HashSet;
// import java.util.Scanner;

// public class FEatingCandies {

//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int t=sc.nextInt();
//         while(t-->0){
//             int n=sc.nextInt();
        
//             int[] arr=new int[n];
//             for(long i=0;i<n;i++){
//                 arr[(int)i]=sc.nextInt();
//             }
            
//             long maxi=0;
//             int l=0;
//             int r=n-1;
//             long sum1=0;
//             long sum2=0;
//             while(l<=r){
//                 if(sum1<sum2){
//                     sum1+=arr[l++];
//                 }
//                 else{
//                     sum2+=arr[r--];
//                 }
//                 if(sum1==sum2){
//                     maxi=Math.max(maxi, l+n-r-1);
//                 }
//             }
//             System.out.println(maxi);
//         }
//     }
// }