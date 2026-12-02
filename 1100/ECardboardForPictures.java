import java.util.Scanner;

public class ECardboardForPictures {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long c=sc.nextLong();
            int a[]=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }

            double w=Math.sqrt((double) c);

            long low=1;
            long high=(long) w+1;
            while(low<=high){
                long mid=low+(high-low)/2;
                long sum=0;
                for(int i=0;i<n;i++){
                    sum+=(a[i]+mid*2)*(a[i]+mid*2);
                    if(sum>c) break;
                }
                if(sum>c){
                    high=mid-1;                   
                }
                else if(sum<c){
                    low=mid+1;
                }
                else{
                    System.out.println(mid);
                    break;
                }
            }
        }
    }
}