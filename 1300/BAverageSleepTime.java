import java.util.Scanner;

public class BAverageSleepTime {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();

        int []a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        long sum=0;
        double total=0;
        for(int i=0;i<k;i++){
            sum+=a[i];
        }
        total=sum;
        for(int i=k;i<n;i++){
            sum+=a[i];
            sum-=a[i-k];

            total+=sum;
        }
        System.out.printf("%.6f", total/(n-k+1)); //as written atleast 6 decimal values 
    }
}