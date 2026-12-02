import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CKefaAndPark {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int arr[]=new int[n];
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            adj.add(new ArrayList<>());
        }
        
        for(int i=0;i<n-1;i++){
            int x=sc.nextInt()-1;
            int y=sc.nextInt()-1;
            adj.get(x).add(y);
            adj.get(y).add(x);
        }
        
        boolean[] visited=new boolean[n];
        visited[0]=true;

        int ans=dfs(0,n,m,adj,0,arr,visited);

        System.out.println(ans);
    }

    public static int dfs(int st,int n,int m,List<List<Integer>> adj,int cat,int[] arr,boolean[] visited){
        if(arr[st]==1) cat++;
        else cat=0;

        if(cat>m) return 0;

        boolean isLeaf=true;  
        int ans=0;  

        for(int a:adj.get(st)){
            if(!visited[a]){
                isLeaf=false;
                visited[a]=true;
                 ans+=dfs(a, n, m, adj, cat, arr, visited);
            }
        }
        if(isLeaf) return 1;

        return ans;
    }
}

        // wee can avoid use of visited
// import java.util.*;

// public class CKefaAndPark {

//     static ArrayList<ArrayList<Integer>> adj;
//     static int[] cat;
//     static int m;
//     static int ans = 0;

//     static void dfs(int node, int parent, int consecutiveCats) {

//         if (cat[node] == 1) {
//             consecutiveCats++;
//         } else {
//             consecutiveCats = 0;
//         }

//         // Too many consecutive cats
//         if (consecutiveCats > m) {
//             return;
//         }

//         boolean isLeaf = true;

//         for (int next : adj.get(node)) {

//             if (next == parent) {
//                 continue;
//             }

//             isLeaf = false;

//             dfs(next, node, consecutiveCats);
//         }

//         // Valid leaf = restaurant
//         if (isLeaf) {
//             ans++;
//         }
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         m = sc.nextInt();

//         cat = new int[n];

//         for (int i = 0; i < n; i++) {
//             cat[i] = sc.nextInt();
//         }

//         adj = new ArrayList<>();

//         for (int i = 0; i < n; i++) {
//             adj.add(new ArrayList<>());
//         }

//         for (int i = 0; i < n - 1; i++) {

//             int u = sc.nextInt() - 1;
//             int v = sc.nextInt() - 1;

//             adj.get(u).add(v);
//             adj.get(v).add(u);
//         }

//         dfs(0, -1, 0);

//         System.out.println(ans);
//     }
// }