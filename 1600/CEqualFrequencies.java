import java.util.*;


public class CEqualFrequencies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int[] freq = new int[26];
            for (int i = 0; i < n; i++) {
                int idx = s.charAt(i) - 'a';
                freq[idx]++;
            }

            Integer[] chars = new Integer[26];
            for (int i = 0; i < 26; i++) {
                chars[i] = i;
            }

            // Characters with highest frequency first
            Arrays.sort(chars, (a, b) -> freq[b] - freq[a]);

            int changes = n;
            int op_k=1;
            for (int k = 1; k <= Math.min(n, 26); k++) {
                if (n % k != 0)
                    continue;

                int need = n / k;
                int unchanged=0;

                for(int i=0;i<k;i++){
                    unchanged+=Math.min(need,freq[chars[i]]);
                }
                if(n-unchanged<changes){
                    changes=n-unchanged;
                    op_k=k;
                }
            }
            HashMap<Character,Integer> map=new HashMap<>();

            int quota=n/op_k;
            for(int i=0;i<op_k;i++){
                char ch=(char) ('a'+chars[i]);
                map.put(ch,quota);
            }

            char[] ans=new char[n];

            for(int i=0;i<n;i++){
                char c=s.charAt(i);
                if(map.containsKey(c) && map.get(c)>0){
                    ans[i]=c;
                    map.put(c,map.get(c)-1);
                }
            }

            for(int i=0;i<n;i++){
                if(ans[i]!='\0') continue;

                for(char c:map.keySet()){
                    if(map.get(c)>0){
                        ans[i]=c;
                        map.put(c,map.get(c)-1);
                        break;
                    }
                }
            }

            System.out.println(changes);
            System.out.println(new String(ans));
        }
        System.out.println();
    }
}