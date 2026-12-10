import java.util.*;
public class CSimpleStrings {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=s.length();
        
        char c[]=s.toCharArray();
        for(int i=1;i<n;i++){
            if(c[i]==c[i-1]){
                for(char b='a';b<='z';b++){
                    if(b != c[i-1] && 
                       (i == n-1 || b != c[i+1])){
                        c[i]=b;
                        break;
                    }
                }
            }
        }
        System.out.println(new String(c));
    }
}