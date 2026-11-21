import java.util.Scanner;

public class CYarikAndArray {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            
            long arr[]=new long[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextLong();
            }

            long maxSum=arr[0];
            long sum=arr[0];
            for(int i=1;i<n;i++){
               if(Math.abs(arr[i])%2!=Math.abs(arr[i-1])){
                sum=Math.max(arr[i],sum+arr[i]);
               }else{
                sum=arr[i];
               }
               maxSum=Math.max(maxSum,sum);
            }
            System.out.println(maxSum);
        }
    }
}