import java.util.*;

public class DStrongVertices {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int a[]=new int[n];
            int b[]=new int[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            int maxi=Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                b[i]=a[i]-sc.nextInt();
                maxi=Math.max(maxi,b[i]);
            }    
            
            ArrayList<Integer> list=new ArrayList<>();
            int cnt=0;
            for(int i=0;i<n;i++){
                if(b[i]==maxi){
                    cnt++;
                    list.add(i+1);
                }
            }

            System.out.println(cnt);
            for(int i=0;i<list.size();i++){
                System.out.print(list.get(i)+" ");
            }

            System.out.println();
        }
    }
}