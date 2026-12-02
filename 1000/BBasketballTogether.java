import java.util.Arrays;
import java.util.Scanner;

public class BBasketballTogether {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long d=sc.nextLong();

        long arr[]=new long[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextLong();
        }
        Arrays.sort(arr);

        int i=n-1;
        int win=0;
        while(n>=0 && i>=0){
          long need= d/arr[i]+1;
          if(n<need) break;
          n-=need;
          i--;
          win++;
        }

        System.out.println(win);
    }
}