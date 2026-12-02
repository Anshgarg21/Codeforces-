import java.util.Scanner;

public class ABuyingTorches {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();

        while(t-->0){
            long x=sc.nextLong();
            long y=sc.nextLong();
            long k=sc.nextLong();
            long op=0;

            long d=y*k+k;
            long a=d-1;
            if(a%(x-1)==0){
                op+=a/(x-1);
            }
            else{
                op+=a/(x-1)+1;
            }
            op+=k;
            
            System.out.println(op);
        }
        sc.close();
    }
}