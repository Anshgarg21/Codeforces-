import java.util.Scanner;

public class CDecreasingString{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String s=sc.next();
            long pos=sc.nextLong();
            int n=s.length();

            StringBuilder sb=new StringBuilder(n);           
           
           for(int i=0;i<s.length();i++){
               char c=s.charAt(i);
               while(sb.length()>0 && sb.charAt(sb.length()-1)>c && pos>n){
                sb.setLength(sb.length()-1);
                pos-=n;
                n--;
               }
               sb.append(c);
            }

            while (pos > n) {
				sb.setLength(sb.length() - 1);
				pos -= n;
				--n;
			}

            System.out.print(sb.charAt((int)pos-1));
        }
    }
}