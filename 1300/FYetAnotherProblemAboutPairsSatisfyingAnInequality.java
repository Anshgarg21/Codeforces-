import java.util.ArrayList;
import java.util.Scanner;

public class FYetAnotherProblemAboutPairsSatisfyingAnInequality{
    static int lowerBound(ArrayList<Integer> list, int target) {
        int low = 0;
        int high = list.size();

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];

            for(int i=0;i<n;i++){
               arr[i]=sc.nextInt();
            }
            ArrayList<Integer> list=new ArrayList<>();
            
            long ans=0;
            for(int i=0;i<n;i++){
               if(arr[i]<i+1) {
                ans+=lowerBound(list,arr[i]);
                   list.add(i+1);
               }
            }

            System.out.println(ans);
        }
    }
}