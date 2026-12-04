import java.util.Arrays;
import java.util.Scanner;

public class CNestedSegments {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();

            int arr[][]=new int[n][3];
            for(int i=0;i<n;i++){
               arr[i][0]=sc.nextInt();
               arr[i][1]=sc.nextInt();
               arr[i][2]=i+1;
            }

            Arrays.sort(arr,(a,b)->{
                if(a[0]!=b[0]){
                    return Integer.compare(a[0],b[0]);
                }
                return Integer.compare(b[1], a[1]);
            });

        int maxR = arr[0][1];
        int maxId = arr[0][2];

        for (int i = 1; i < n; i++) {
            if (arr[i][1] <= maxR) {
                System.out.println(arr[i][2] + " " + maxId);
                return;
            }
            maxR = arr[i][1];
            maxId = arr[i][2];
        }

        System.out.println("-1 -1");
        
    }
}