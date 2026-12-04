import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ECyclicComponents {
    static List<Integer>[] adj;
    static boolean vis[];
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int m=sc.nextInt();

            adj=new ArrayList[n];
            vis = new boolean[n];

            for(int i=0;i<n;i++){
               adj[i]=new ArrayList<>();
            }

            for(int i=0;i<m;i++){
                int u=sc.nextInt()-1;
                int v=sc.nextInt()-1;
                adj[u].add(v);
                adj[v].add(u);
            }
            
            int cnt=0;
            for(int i=0;i<n;i++){
                if(!vis[i]){
                    if(isCycle(i)){
                        cnt++;
                    }
                }
            }

            System.out.println(cnt);
    }

    public static boolean isCycle(int u){
        vis[u]=true;
        boolean ans=true;

        if(adj[u].size()!=2) ans= false;
        
        for(int i:adj[u]){
            if(!vis[i]){
                if(!isCycle(i)){
                    ans=false;
                }
            }
        }
        return ans;
    }
}