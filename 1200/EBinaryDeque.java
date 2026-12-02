import java.util.Scanner;

public class EBinaryDeque {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int s=sc.nextInt();
            int a[]=new int[n];

            int sum=0;
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
                sum+=a[i];
            }
            if(sum<s) {
                System.out.println(-1);
                continue;
            }    

            int i=0;
            int maxi=0;
            sum=0;
            for(int j=0;j<n;j++){
                sum+=a[j];
                while(sum>s){
                    sum-=a[i];
                    i++;
                }
                maxi=Math.max(maxi,j-i+1);
            }
            
            System.out.println(n-maxi);
        }
    }
}