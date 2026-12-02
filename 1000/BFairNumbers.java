import java.util.Scanner;

public class BFairNumbers {
    public static boolean isfair(long s){
        long m=s;
        while(m>0){
            long temp=m%10;
            m=m/10;
            if(temp!=0 && s%temp!=0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
         long n=sc.nextLong();  
         while(!isfair(n)){
            n++;
         } 
         System.out.println(n);
        }
        sc.close();
    }
}