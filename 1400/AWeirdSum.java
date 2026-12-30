import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AWeirdSum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();

        Map<Integer, ArrayList<Integer>> x = new HashMap<>();
        Map<Integer, ArrayList<Integer>> y = new HashMap<>();
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int color=sc.nextInt();
                if(!x.containsKey(color)){
                    x.put(color,new ArrayList<>());
                    y.put(color,new ArrayList<>());
                }
                x.get(color).add(i);
                y.get(color).add(j);
            }
        }
        
        long sum=0;
        for(int color:x.keySet()){

            ArrayList<Integer> row=x.get(color);
            ArrayList<Integer> col=y.get(color);

            Collections.sort(row, Collections.reverseOrder());
            Collections.sort(col, Collections.reverseOrder());

            int size=row.size();

            for(int i=0,j=size-1;i<row.size();i++,j-=2){
                sum+=(long) j * row.get(i);
                sum+=(long) j * col.get(i);
            }
        }

        System.out.println(sum);
    }
}