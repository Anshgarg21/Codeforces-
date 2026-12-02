// import java.math.BigInteger;
// import java.util.Arrays;
// import java.util.Scanner;

// public class BBeautifulArray {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
       
//         int t=sc.nextInt();
//         while(t-->0){
//             int n=sc.nextInt();
//             BigInteger k=new BigInteger(sc.next());
//             BigInteger b=new BigInteger(sc.next());
//             BigInteger s=new BigInteger(sc.next());
            
//             BigInteger min=k.multiply(b);
//             BigInteger max=min.add(BigInteger.valueOf(n).multiply(k.subtract(BigInteger.ONE)));      
//             if(min.compareTo(s)>0 || max.compareTo(s)<0) {
//                 System.out.println("-1");
//                 continue;
//             }
//             BigInteger arr[]=new BigInteger[n];
//             Arrays.fill(arr, BigInteger.ZERO);
            
//             arr[n-1]=min;

//             BigInteger d=s.subtract(min);
            
//             int i=0;
//             while(i<n && d.compareTo(BigInteger.ZERO)>0){
//                 if(d.compareTo(k)>=0){
//                     arr[i] = arr[i].add(k.subtract(BigInteger.ONE));
//                      d = d.subtract(k.subtract(BigInteger.ONE));
//                 }
//                 else{
//                     arr[i]=arr[i].add(d);
//                     d=BigInteger.ZERO;
//                 }
//                 i++;
//             }

//             for(i=0;i<n;i++){
//                 System.out.print(arr[i]+" ");
//             }
//             System.out.println();
//         }
//     }
// }


// another and cleaner way 
import java.math.BigInteger;
import java.util.Scanner;

public class BBeautifulArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            BigInteger k = new BigInteger(sc.next());
            BigInteger b = new BigInteger(sc.next());
            BigInteger s = new BigInteger(sc.next());

            BigInteger min = k.multiply(b);

            // CHANGED 1: Maximum sum includes all n elements
            BigInteger max = min.add(
                BigInteger.valueOf(n).multiply(k.subtract(BigInteger.ONE))
            );

            if (min.compareTo(s) > 0 || max.compareTo(s) < 0) {
                System.out.println("-1");
                continue;
            }

            BigInteger[] arr = new BigInteger[n];

            // CHANGED 2: Removed Arrays.fill()
            for (int j = 0; j < n; j++) {
                arr[j] = BigInteger.ZERO;
            }

            arr[n - 1] = min;

            BigInteger d = s.subtract(min);

            // CHANGED 3: i < n (distribute across all n elements)
            int i = 0;
            while (i < n && d.compareTo(BigInteger.ZERO) > 0) {

                // CHANGED 4: Simplified distribution using min()
                BigInteger take = d.min(k.subtract(BigInteger.ONE));

                arr[i] = arr[i].add(take);
                d = d.subtract(take);

                i++;
            }

            for (i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}