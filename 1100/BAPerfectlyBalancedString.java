import java.util.HashSet;
import java.util.Scanner;

public class BAPerfectlyBalancedString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
           String s=sc.nextLine();
           int n=s.length();
           HashSet<Character> set=new HashSet<>();
           int k=0;
           for(;k<n;k++){
            if(set.contains(s.charAt(k))){
                break;
            }else{
                set.add(s.charAt(k));
            }
           }
           
           boolean val=true;
           for(int i=k;i<n;i++){
            if(s.charAt(i)!=s.charAt(i-k)){
                System.out.println("NO");
                val=false;
                break;
            }
           }
           if(val) System.out.println("YES");
        }
    }
}
