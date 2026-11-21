import java.util.Scanner;

public class DDistinctSplit {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
           int n=sc.nextInt();
           int[] pre=new int[n];
           int seen[]=new int[26];

           String s=sc.next();
           int  cnt=0;
           for(int i=0;i<n;i++){
             int a=s.charAt(i)-'a';
             if(seen[a]==0){
                cnt++;
                seen[a]=1;
             }
             pre[i]=cnt;
           }

           seen = new int[26];
           cnt=0;
           for(int i=n-1;i>0;i--){
             int a=s.charAt(i)-'a';
             if(seen[a]==0){
                cnt++;
                seen[a]=1;
             }
             pre[i-1]+=cnt;
           }

           int maxi=0;
           for(int i=0;i<n-1;i++){
             maxi=Math.max(maxi,pre[i]);
           }

           System.out.println(maxi);
        }
    }
}

// import java.util.Scanner;

// public class DDistinctSplit {

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int t = sc.nextInt();

//         while (t-- > 0) {
//             int n = sc.nextInt();
//             String s = sc.next();

//             int[] freq = new int[26];

//             // Count all characters initially
//             for (int i = 0; i < n; i++) {
//                 freq[s.charAt(i) - 'a']++;
//             }

//             int suffixDistinct = 0;

//             // Number of distinct characters in whole string
//             for (int i = 0; i < 26; i++) {
//                 if (freq[i] > 0) {
//                     suffixDistinct++;
//                 }
//             }

//             int prefixDistinct = 0;
//             int[] seen = new int[26];

//             int ans = 0;

//             // Move characters from suffix to prefix
//             for (int i = 0; i < n - 1; i++) {

//                 int x = s.charAt(i) - 'a';

//                 // Add to prefix
//                 if (seen[x] == 0) {
//                     seen[x] = 1;
//                     prefixDistinct++;
//                 }

//                 // Remove from suffix
//                 freq[x]--;

//                 if (freq[x] == 0) {
//                     suffixDistinct--;
//                 }

//                 ans = Math.max(ans, prefixDistinct + suffixDistinct);
//             }

//             System.out.println(ans);
//         }
//     }
// }