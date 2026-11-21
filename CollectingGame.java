import java.util.*;

public class CollectingGame {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Number of test cases

		while (t-- > 0) {
			long n = scanner.nextLong(); // Length of the array
			List<Pair> v = new ArrayList<>(); // List to store array elements along with their indices

			// Read the array elements and store them with their indices
			for (int i = 0; i < n; i++) { // O(n)
				long a = scanner.nextLong();
				v.add(new Pair(a, i));
			}

			long[] pre = new long[(int) n]; // Prefix sum array
			// Sort the list based on the array elements
			Collections.sort(v, Comparator.comparingLong(pair -> pair.first)); // O(nlogn)

			// Calculate prefix sums
			pre[0] = v.get(0).first;
			for (int i = 1; i < n; i++) { // O(n)
				pre[i] = pre[i - 1] + v.get(i).first;
			}

			long[] ans = new long[(int) n]; // To store the result for each element

			// Calculate the maximum number of additional elements that can be removed
			for (int i = 0; i < n; i++) { // O(nlogn)
				int j = i;
				int found = i;
				while (j < n) {
					Pair temp = new Pair(pre[j] + 1, Long.MIN_VALUE);

					// Equivalent of C++ lower_bound(v.begin(), v.end(), temp)
					int l = 0, r = v.size();
					while (l < r) {
						int mid = (l + r) >>> 1;
						if (v.get(mid).first < temp.first)
							l = mid + 1;
						else
							r = mid;
					}
					int idx = l;
					idx--;

					if (idx == j) {
						break;
					}
					found += idx - j;
					j = idx;
				}
				ans[(int) v.get(i).second] = found;
			}

			// Output the results for the current test case
			for (int i = 0; i < n; i++) { // O(n)
				System.out.print(ans[i] + " ");
			}
			System.out.println();
		}

		// Time Complexity (TC): O(nlogn)
		// Space Complexity (SC): O(n)
	}

	// Helper class to store pairs of values
	static class Pair {
		long first, second;

		Pair(long first, long second) {
			this.first = first;
			this.second = second;
		}
	}
}