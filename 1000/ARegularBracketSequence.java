// import java.util.Scanner;

// public class CMoveBrackets {
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);

//     int t=sc.nextInt();

//     while(t-->0){
//         int n=sc.nextInt();
//         String s=sc.next();

//         int i=0;
//         int open=0,close=0;
//         while(i<n){
//           if(s.charAt(i)=='('){
//             break;
//           }
//           close++;
//           i++;
//         }
//         i=n-1;
//         while(i>=0){
//           if(s.charAt(i)==')'){
//             break;
//           }
//           open++;
//           i--;
//         }

//         System.out.println(Math.max(open,close));
//     }
//   }
// }

// wrong fails for test case "())(()

// import java.util.Scanner;

// public class CMoveBrackets {

//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int t=sc.nextInt();

//     while(t-->0){
//         int n=sc.nextInt();
//         String s=sc.next();
        
//         int open=0;
//         for(int i=0;i<n;i++){
//             if(s.charAt(i)=='(') open++;
//             else{
//                 if(open>0) open--;
//                 else open=0;
//             }
//         }

//         System.out.println(open);
//     }  
//    }
// }

// another way 
import java.util.*;

public class ARegularBracketSequence {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int balance = 0;
            int minBalance = 0;

            for (char ch : s.toCharArray()) {
                if (ch == '(') {
                    balance++;
                } else {
                    balance--;
                }

                minBalance = Math.min(minBalance, balance);
            }

            int ans = -minBalance;

            System.out.println(ans);
        }
    }
}