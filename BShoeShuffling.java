import java.util.Scanner;

public class BShoeShuffling {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long arr[]=new long[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextLong();
            }

            int i=0;
            int j=0;
            long ans[]=new long[n];
            while(j<n){
                while(i<n && arr[i]==arr[j]){
                    i++;
                }
                if(i-j-1==0){
                    System.out.println(-1);
                    j=-1;
                    break;
                }
                for(int k=j;k<i-1;k++){
                   ans[k]=k+1+1;
                }
                ans[i-1]=j+1;

                j=i;
            }
            if (j != -1) {
                for (long x : ans) {
                    System.out.print(x + " ");
                }
                System.out.println();
            }
        }
    }
}