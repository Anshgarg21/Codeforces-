import java.util.Scanner;

public class BArrayMerging {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            long a[]=new long[n];
            long b[]=new long[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextLong();
            }
            for(int i=0;i<n;i++){
                b[i]=sc.nextLong();
            }

            int i=0;
            int j=0;
            long ma[]=new long[2*n+1];
            while(i<n){
                while(j<n && a[i]==a[j]){
                    j++;
                }
                ma[(int)a[i]]=Math.max(ma[(int)a[i]],j-i);
                i=j;
            }

            i=0;
            j=0;
            long mb[]=new long[2*n+1];
            while(i<n){
                while(j<n && b[i]==b[j]){
                    j++;
                }
                mb[(int)b[i]]=Math.max(mb[(int)b[i]],j-i);
                i=j;
            }

            int maxi=0;

            for(i=0;i<2*n+1;i++){
               maxi=Math.max(maxi,(int) (ma[i]+mb[i]));
            }
            System.out.println(maxi);
        }
    }
}