import java.util.Scanner;

public class BJustEatIt {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            long[] a = new long[n];
            long yaseer=0;

            for(int i=0;i<n;i++){
                a[i]=sc.nextLong();
                yaseer+=a[i];
            }
            long mini=Math.min(a[0],a[n-1]);

            long adel1=0;
            long curr1=0;
           
               for(int i=1;i<n;i++){
                  curr1+=a[i];
                  if(curr1>adel1) adel1=curr1;
                  if(curr1<0) curr1=0;
                }
               
            long adel2=0;
            long curr2=0;
                for(int i=0;i<n-1;i++){
                  curr2+=a[i];
                  if(curr2>adel2) adel2=curr2;
                  if(curr2<0) curr2=0;
                }

            if(adel1>=yaseer || adel2>=yaseer)System.out.println("NO");
            else System.out.println("YES");
        }
    }
}