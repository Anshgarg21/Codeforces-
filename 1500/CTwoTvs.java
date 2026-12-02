// import java.util.Arrays;
// import java.util.Scanner;

// public class CTwoTvs {

//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         long arr[][]=new long[n][2];
//         for(int i=0;i<n;i++){
//             arr[i][0]=sc.nextLong();
//             arr[i][1]=sc.nextLong();
//         }
//         Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));
//         // long e1=-1,e2=-1;
//         // for(int i=0;i<n;i++){
//         //     long start=arr[i][0];
//         //     long end=arr[i][1];

//         //     if(start>e1){
//         //         e1=end;
//         //     }
//         //     else if(start>e2){
//         //         e2=end;
//         //     }
//         //     else{
//         //         System.out.println("NO");
//         //         return ;
//         //     }
//         // }
//         // System.out.println("YES");



//     }
// }

   // using line sweep
  import java.util.*;

public class CTwoTvs {

    static class Event {
        long time;
        int type;

        Event(long time, int type) {
            this.time = time;
            this.type = type;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Event> events = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            long l = sc.nextLong();
            long r = sc.nextLong();

            events.add(new Event(l, 1));   // start
            events.add(new Event(r, -1));  // end
        }

        Collections.sort(events, (a, b) -> {
            if (a.time != b.time) {
                return Long.compare(a.time, b.time);
            }

            // IMPORTANT: start before end
            return Integer.compare(b.type, a.type);
        });

        int active = 0;

        for (Event e : events) {
            active += e.type;

            if (active > 2) {
                System.out.println("NO");
                return;
            }
        }

        System.out.println("YES");
    }
}