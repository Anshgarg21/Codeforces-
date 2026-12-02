import java.util.Scanner;

public class AReverseASubstring {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=sc.next();

        char c=s.charAt(n-1);
        int l=n-1,r=n-1;
        boolean flag=false;
        for(int i=n-2;i>=0;i--){
            if(s.charAt(i)>c){
                l=i;
                flag=true;
                break;
            }else{
                c=s.charAt(i);
                r=i;
            }
        }

        if(flag){
            System.out.println("YES");
            System.out.println((l+1)+" "+(r+1));
        }else{
            System.out.println("NO");
        }    
    }
}

// import java.util.Scanner;

// public class ReverseSubstring {
// 	public static void main(String[] args) {
// 		// Create a Scanner object to read input
// 		Scanner scanner = new Scanner(System.in);

// 		// Read the length of the string
// 		long n = scanner.nextLong();

// 		// Read the string of length n
// 		String s = scanner.next();

// 		// Flag to check if a suitable substring is found
// 		boolean flag = false;

// 		// Iterate through the string to find a pair of characters
// 		// where the current character is greater than the next character
// 		for (int i = 0; i < n - 1; i++) {
// 			// If the current character is greater than the next one,
// 			// it means we can reverse this substring to make the string lexicographically smaller
// 			if (s.charAt(i) > s.charAt(i + 1)) {
// 				System.out.println("YES");
// 				// Output the 1-based indices of the substring to reverse
// 				System.out.println((i + 1) + " " + (i + 2));
// 				flag = true; // Set the flag indicating a solution was found
// 				break; // Exit the loop as we found a valid substring
// 			}
// 		}

// 		// If no such pair was found, output "NO"
// 		if (!flag) {
// 			System.out.println("NO");
// 		}

// 		// Close the scanner
// 		scanner.close();
// 	}

// 	// Time Complexity (TC): O(n) = O(3*10^5)
// 	// Space Complexity (SC): O(n) = O(3*10^5)
// }
