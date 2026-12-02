import java.util.Scanner;

public class CDoubleEndedStrings {
    //optimisations possible dp etc. and different ways to get substrings
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String s=sc.next();
            String k=sc.next();
            int len=0;
            for(int i=0;i<k.length();i++){
               for(int j=i+1;j<=k.length();j++){
                if(s.contains(k.substring(i, j))){
                    len=Math.max(len, j-i);
                }
               }
            }
            System.out.println(s.length()+k.length()-2*len);
        }
    }
}