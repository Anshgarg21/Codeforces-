import java.util.Arrays;
import java.util.Scanner;

public class AThreePiles {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int a[]=new int[3];
            for(int i=0;i<3;i++){
                a[i]=sc.nextInt();
            }
            Arrays.sort(a);
            if(a[1]-a[0]==1 && a[2]-a[1]==1){
                System.out.println("YES");
            }else{
                System.out.println("NO");
 
            }
        }
    }
}