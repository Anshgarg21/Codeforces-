// import java.util.*;

// public class DMatryoshkas {

//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int t=sc.nextInt();
//         while(t-->0){
//             int n=sc.nextInt();
//             int arr[]=new int[n];
//             for(int i=0;i<n;i++){
//                 arr[i]=sc.nextInt();
//             }
//             Arrays.sort(arr);
//             int i=0,ans=0,last=0,prev=-1;
//             while(i<n){
//                 int x=arr[i];
//                 if(i!=0 && x!=prev+1){
//                     last=0;
//                 }
//                 int freq=0;
//                 while(i<n && arr[i]==x){
//                     freq++;
//                     i++;
//                 }
//                 ans+=Math.max(0, freq-last);
//                 prev=x;
//                 last=freq;
                
//             }
//             System.out.println(ans);
//         }
//     }
// }

import java.util.*;

public class DMatryoshkas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();

            List<Integer> v = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                v.add(scanner.nextInt());
            }

            Map<Integer, Integer> cnt = new HashMap<>();

            for (int i = 0; i < n; i++) {
                cnt.put(v.get(i), cnt.getOrDefault(v.get(i), 0) + 1);
            }

            int ans = 0;

            for (Map.Entry<Integer, Integer> entry : cnt.entrySet()) {
                int ele = entry.getKey();
                int fre = entry.getValue();

                ans += Math.max(0, fre - cnt.getOrDefault(ele - 1, 0));
            }

            System.out.println(ans);
        }

        scanner.close();
    }
}