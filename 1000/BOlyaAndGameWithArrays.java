import java.util.Scanner;

public class BOlyaAndGameWithArrays {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();

        while(t-->0){
            long n=sc.nextLong();

            long globalmin=Long.MAX_VALUE;
            long sum=0;
            long smallestsecmin=Long.MAX_VALUE;

            for(int i=0;i<n;i++){
                long m=sc.nextLong();

                long min1=Long.MAX_VALUE;
                long min2=Long.MAX_VALUE;
                for(int j=0;j<m;j++){
                    long x=sc.nextLong();
                    if(x<min1){
                        min2=min1;
                        min1=x;
                    }
                    else if(x<min2){
                        min2=x;
                    }
                }

                globalmin=Math.min(min1, globalmin);
                sum+=min2;
                smallestsecmin=Math.min(smallestsecmin, min2);
            }

            System.out.println(sum+globalmin-smallestsecmin);
        }
    }
}