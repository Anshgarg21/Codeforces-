import java.util.Scanner;

public class APicnicForTwo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int a=sc.nextInt();
            int b=sc.nextInt();

            int arr[]=new int[n];
            int i=0;
            while (true) {
                if(arr[i] == 1) break;
                else arr[i]=1;
                i=(i+a)%n;
            }
            int cnt=0;
            while (true) {
                if(arr[i] == 2)break;
                else arr[i]+=1;
                i=(i+b)%n;
            }
            for( i=0;i<n;i++){
                if(arr[i]==2) cnt++;
            }
            
            System.out.println(cnt);
        }
    }
}
