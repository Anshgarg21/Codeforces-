import java.util.*;
public class BStoneAgeProblem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        long sum=0;
        
        ArrayList<pair> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            int a=sc.nextInt();
            list.add(new pair(a,0));
            sum+=a;
        }

        pair gval=new pair(0,-1);
        int i=1;
        while(q-->0){
          int type=sc.nextInt();

          if(type==2){
            int val=sc.nextInt();  
            sum=(long)n*val;
            gval.first=val;
            gval.second=i;
          }
          else{
            int idx=sc.nextInt()-1;
            int val=sc.nextInt();

            int ogval=0;
            if(list.get(idx).second>gval.second){
                ogval=list.get(idx).first;
            }else{
                ogval=gval.first;
            }

            list.get(idx).first=val;
            list.get(idx).second=i;

            sum=sum+(val-ogval);
          }
          i++;
          System.out.println(sum);
        }
    }
    public static class pair{
        int first;
        int second;
        pair(int f,int s){
            this.first=f;
            this.second=s;
        }
    }
}
