import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class CVirus {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            int arr[]=new int[m];
            for(int i=0;i<m;i++){
                arr[i]=sc.nextInt();
            }
            Arrays.sort(arr);

            List<Integer> ans=new ArrayList<>();
            for(int i=0;i<m-1;i++){
                ans.add(arr[i+1]-arr[i]-1);
            }
            ans.add(n-arr[m-1]+arr[0]-1);

            Collections.sort(ans,Collections.reverseOrder());

            int safe=0;
            int days=0;
            for(int gap:ans){
                int rem=gap-2*days;
                if(rem<=0){
                    break;
                }else if(rem==1){
                    safe++;
                    break;
                }else{
                    safe+=rem-1;
                    days+=2;
                }
            }
            // int numSaved = 0, numDays = 0; // Initialize counters for saved houses and days

			// for (int gap : gaps) {
			// 	int currGap = gap - numDays * 2; // Adjust current gap by the number of days passed
			// 	if (currGap > 0) {
			// 		numSaved++; // Protect the left side of the current gap

			// 		currGap -= 2; currgap -1 as i saved 1 house that is left side and one that got infected on the right side
            // // Protect the right side and all elements in the range
			// 		if (currGap > 0)
			// 			numSaved += currGap;

			// 		numDays += 2; // Increment the number of days
			// 	}
			// }
            System.out.println(n-safe);
        }
    }
}