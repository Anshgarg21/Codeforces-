// import java.util.Scanner;

// public class DBlackAndWhiteStripe {
//    public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int t=sc.nextInt();

//     while(t-->0){
//         int n=sc.nextInt();
//         int k=sc.nextInt();

//         StringBuilder sb=new StringBuilder();
//         sb.append(sc.next());
        
//         int start=0,black=0,white=0;
//         int end=k-1;
//         for(int i=0;i<k;i++){
//            if(sb.charAt(i)=='B') black++;
//            else white++;
//         }
//         int min=white;

//         while(end<n-1){
//             if(sb.charAt(start)=='B') black--;
//             else white--;
//             if(sb.charAt(end+1)=='B') black++;
//             else white++;
            
//             start++;
//             end++;
//             min=Math.min(min,white);
//         }

//         System.out.println(min);
//     }
//    }
// }


import java.util.Scanner;

public class DBlackAndWhiteStripe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            String s = sc.next();

            int white = 0;

            // Calculate white cells in first window
            for (int i = 0; i < k; i++) {
                if (s.charAt(i) == 'W') {
                    white++;
                }
            }

            int min = white;

            // Sliding window
            for (int i = k; i < n; i++) {

                // Remove outgoing element
                if (s.charAt(i - k) == 'W') {
                    white--;
                }

                // Add incoming element
                if (s.charAt(i) == 'W') {
                    white++;
                }

                min = Math.min(min, white);
            }

            System.out.println(min);
        }
    }
}

