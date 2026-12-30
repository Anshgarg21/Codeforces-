import java.util.*;

public class CDeepDownBelow {
    static class Cave {
        int need;
        int monsters;

        Cave(int need, int monsters) {
            this.need = need;
            this.monsters = monsters;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            int n = sc.nextInt();
            Cave[] cave=new Cave[n];

            for (int i = 0; i < n; i++) {
                int k = sc.nextInt();                
                int need=0;
                for(int j=0;j<k;j++){
                    int armor=sc.nextInt();
                    need=Math.max(armor-j,need);
                }
                cave[i]=new Cave(need,k);
            }

            Arrays.sort(cave,(a,b) -> Integer.compare(a.need,b.need));

            int answer=0;
            int power=0;
            for(Cave c:cave){
                answer=Math.max(c.need-power+1,answer);
                power+=c.monsters;
            }

            System.out.println(answer);
        }
    }
}