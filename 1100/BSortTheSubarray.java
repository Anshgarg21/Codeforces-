import java.util.Scanner;

public class BSortTheSubarray {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int a[]=new int[n];
            int b[]=new int[n];

            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            for(int i=0;i<n;i++){
                b[i]=sc.nextInt();
            }

            int c1=-1;
            int c2=-1;

            for(int i=0;i<n;i++){
                if(a[i]!=b[i]){
                   if(c1==-1){
                    c1=i;
                   }
                   else {
                    c2=i;
                   }
                }
            }

            int i=c1-1;
            while(i>=0){
                if(b[i]<=b[i+1]){
                    i--;
                }else{
                    break;
                }
            }
            i=i+1;
            int j=c2+1;
            while(j<n){
                if(b[j]>=b[j-1]){
                    j++;
                }else{
                    break;
                }
            }
            j=j-1;

            System.out.println(i+1 +" "+ (j+1));
        }
    }
}