import java.util.*;

public class ERomanticGlasses {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            HashSet<Long> set = new HashSet<>();
            set.add(0L);
            boolean flag=false;
            long sum=0;
            for(int i=0;i<n;i++){
                int a=sc.nextInt();
                if(i%2==0){
                    sum+=a;
                }else{
                    sum-=a;
                }
                if(set.contains(sum)){
                    flag=true;
                }
                set.add(sum);
            }

            if(flag) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}

// import java.util.*;

// public class RomanticGlasses {
// 	public static void main(String[] args) {
// 		Scanner scanner = new Scanner(System.in);
// 		int t = scanner.nextInt(); // Read the number of test cases
// 		while (t-- > 0) {
// 			solve(scanner); // Solve each test case
// 		}
// 		scanner.close();
// 	}

// 	private static void solve(Scanner scanner) {
// 		int n = scanner.nextInt(); // Read the number of glasses
// 		int[] v = new int[n]; // Array to store the amount of juice in each glass
// 		for (int i = 0; i < n; i++) {
// 			v[i] = scanner.nextInt(); // Read the juice amounts
// 		}

// 		// Arrays to store prefix sums for odd and even indexed glasses
// 		long[] prefixEven = new long[n];
// 		long[] prefixOdd = new long[n];

// 		// Initialize prefix sums
// 		prefixEven[0] = v[0];
// 		int flag = 0; // Flag to check if a valid subarray is found
// 		Map<Long, Integer> mp = new HashMap<>(); // Map to store the differences of prefix sums

// 		// Initialize the map with the difference of the first element
// 		mp.put(prefixOdd[0] - prefixEven[0], 1);

// 		for (int i = 1; i < n; i++) {
// 			// Carry forward the old values
// 			prefixOdd[i] += prefixOdd[i - 1];
// 			prefixEven[i] += prefixEven[i - 1];

// 			// Update prefix sums based on the index parity
// 			if (i % 2 == 1) {
// 				prefixOdd[i] += v[i];
// 			} else {
// 				prefixEven[i] += v[i];
// 			}

// 			// Update the map with the current difference
// 			long diff = prefixOdd[i] - prefixEven[i];
// 			mp.put(diff, mp.getOrDefault(diff, 0) + 1);

// 			// Check if the current difference has been seen before or is zero
// 			if (mp.get(diff) == 2 || diff == 0) {
// 				flag = 1;
// 				break;
// 			}
// 		}

// 		// Output the result based on the flag
// 		if (flag == 1) {
// 			System.out.println("YES");
// 		} else {
// 			System.out.println("NO");
// 		}
// 	}

// 	// Time Complexity (TC): O(n log n)
// 	// Space Complexity (SC): O(n)
// }
