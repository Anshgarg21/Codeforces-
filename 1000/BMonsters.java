import java.util.Scanner;
import java.util.Arrays;
public class BMonsters {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long k=sc.nextLong();

            long arr[][]=new long[n][2];
            for(int i=0;i<n;i++){
                long rem=sc.nextLong() % k;
                if(rem==0)  rem=k;//any value greater than k-1
                arr[i][0]=rem;
                arr[i][1]=i+1;
            }
            
            Arrays.sort(arr,(a,b) -> {
                if(a[0]!=b[0]){
                    return Long.compare(b[0],a[0]);
                }
                return Long.compare(a[1], b[1]);
            });
             
            // int j=n-1;
            // while(arr[j][0]==0){
            //     System.out.print(arr[j][1]+" ");
            //     j--;
            // }
            //if you comment line 15;
            for(int i=0;i<n;i++){
                System.out.print(arr[i][1]+" ");
            }
            System.out.println();
        }
    }
}

//Another way use hashmap

// import java.util.*;

// public class BMonsters {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int t = sc.nextInt();

//         while (t-- > 0) {
//             int n = sc.nextInt();
//             long k = sc.nextLong();

//             HashMap<Long, ArrayList<Integer>> map = new HashMap<>();

//             for (int i = 1; i <= n; i++) {
//                 long a = sc.nextLong();

//                 long rem = a % k;

//                 if (rem == 0) {
//                     rem = k;
//                 }

//                 map.putIfAbsent(rem, new ArrayList<>());
//                 map.get(rem).add(i);
//             }

//             ArrayList<Long> keys = new ArrayList<>(map.keySet());

//             keys.sort(Collections.reverseOrder());

//             for (long key : keys) {
//                 for (int index : map.get(key)) {
//                     System.out.print(index + " ");
//                 }
//             }

//             System.out.println();
//         }

//         sc.close();
//     }
// }
