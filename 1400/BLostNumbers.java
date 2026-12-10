import java.util.*;

public class BLostNumbers {
	static int query(Scanner in, int i, int j) {
		System.out.println("? " + (i + 1) + " " + (j + 1)); // ask product of a[i] and a[j]
		System.out.flush(); // ensure the judge receives the query
		return in.nextInt(); // read product a[i] * a[j]
	}

	static int common(int[] a, int[] b) { // return the shared element between two pairs
		return (a[0] == b[0] || a[0]==b[1]) ? a[0] : a[1];
	}

	static int other(int[] p, int a) { // return the other value in the pair given one of them
		return p[0] == a ? p[1] : p[0];
	}

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in); // reads answers to our queries

		int[] arr = {4, 8, 15, 16, 23, 42}; // all allowed values

		Map<Integer, int[]> m = new HashMap<>();
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				m.put(arr[i] * arr[j], new int[] {arr[i], arr[j]}); // product uniquely identifies the pair
			}
		}

		int[] ans = new int[6];

		int[] p1 = m.get(query(in, 0, 1)); // pair for product a0 * a1
		int[] p2 = m.get(query(in, 1, 2)); // pair for product a1 * a2
		ans[1] = common(p1, p2); // the shared value is a1
		ans[0] = other(p1, ans[1]); // deduce a0 from (a0, a1)
		ans[2] = other(p2, ans[1]); // deduce a2 from (a1, a2)

		p1 = m.get(query(in, 3, 4)); // pair for product a3 * a4
		p2 = m.get(query(in, 4, 5)); // pair for product a4 * a5
		ans[4] = common(p1, p2); // the shared value is a4
		ans[3] = other(p1, ans[4]); // deduce a3 from (a3, a4)
		ans[5] = other(p2, ans[4]); // deduce a5 from (a4, a5)

		System.out.print("! "); // print final permutation
		for (int x : ans) {
			System.out.print(x + " "); // space-separated
		}
		System.out.println();
		System.out.flush(); // ensure it's sent
	}
}

