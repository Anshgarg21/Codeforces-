
//                        TLE
import java.util.*;
// public class DPlusMinusPermutation {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int t=sc.nextInt();
//         while(t-->0){
//             long n=sc.nextLong();
//             long x=sc.nextLong();
//             long y=sc.nextLong();
            
//             if(x==y){
//                 System.out.println(0);
//                 continue;
//             }
//             long max=n;
//             long min=1;
            
//             long sum=0;
//             for(int i=1;i<=n;i++){
//                 if(i%x==0 && i%y==0) continue;
//                 if(i%x==0) sum+=max--;
//                 if(i%y==0) sum-=min++;
//             }

//             System.out.println(sum);
//         }
//     }
// }

public class DPlusMinusPermutation {
    public static long gcd(long a,long b){
        if(b==0) return a;
        return gcd(b, a%b);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long n=sc.nextLong();
            long x=sc.nextLong();
            long y=sc.nextLong();
            
            long lcm=x/gcd(x,y)*y;
            long l1=n/x-n/lcm;
            long l2=n/y-n/lcm;

            long maxs=l1*(2*n-l1+1)/2;
            long mins=l2*(l2+1)/2;

            System.out.println(maxs-mins);
        }
    }
}
