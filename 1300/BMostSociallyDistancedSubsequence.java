import java.util.ArrayList;
import java.util.Scanner;

public class BMostSociallyDistancedSubsequence {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            ArrayList<Integer> ans = new ArrayList<>();
            ans.add(arr[0]);
            int i = 0;
            int j = 0;

            while (i < n - 1) {
                if (arr[i] < arr[i + 1]) {
                    while (j < n - 1 && arr[j] < arr[j + 1]) {
                        j++;
                    }
                    ans.add(arr[j]);
                    i = j;
                } else {
                    while (j < n - 1 && arr[j] > arr[j + 1]) {
                        j++;
                    }
                    ans.add(arr[j]);
                    i = j;
                }
            }
            
            int h=ans.size();
            System.out.println(h);
            for(int l=0;l<h;l++){
                System.out.print(ans.get(l)+" ");
            }
            System.out.println();
        }
    }
}

// import java.util.*;
// a cleaner logic
// public class Main {
// 	public static void main(String[] args) {
// 		Scanner scanner = new Scanner(System.in);
// 		int t = scanner.nextInt(); // Read the number of test cases
// 		while (t-- > 0) {
// 			int n = scanner.nextInt(); // Read the length of the permutation
// 			int[] a = new int[n];
// 			for (int i = 0; i < n; i++) {
// 				a[i] = scanner.nextInt(); // Read the permutation elements
// 			}

// 			List<Integer> ans = new ArrayList<>(); // To store the resulting subsequence
// 			ans.add(a[0]); // Start with the first element

// 			// Iterate through the permutation to find the subsequence
// 			for (int i = 1; i < n - 1; i++) { // Loop from the second to the second last element
// 				// Check if the current element is a local extremum
// 				if ((long) (a[i] - a[i - 1]) * (a[i + 1] - a[i]) < 0) {
// 					ans.add(a[i]); // Add local extremum to the subsequence
// 				}
// 			}

// 			ans.add(a[n - 1]); // End with the last element

// 			System.out.println(ans.size()); // Output the size of the subsequence
// 			for (int num : ans) {
// 				System.out.print(num + " "); // Output the subsequence elements
// 			}
// 			System.out.println();
// 		}
// 		scanner.close();
// 	}

// 	// Time Complexity (TC): O(n)
// 	// Space Complexity (SC): O(n)
// }
