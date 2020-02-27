import java.util.*;

public class J {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String s = in.next();
		String t = in.next();
		
		// each element of dp stores the index of the next
		// occurence of letter 'a'+row after position col
		// we have one extra column at the front in case
		// the first letter of s and t are the same
		int[][] dp = new int[26][s.length()+1];
		// initialize last column to -1
		for(int r = 0; r < dp.length; ++r) {
			dp[r][dp[0].length-1] = -1;
		}
		
		// fill in the rest of the array
		for(int c = dp[0].length-2; c >= 0; --c){
			for(int r = 0; r < dp.length; ++r) {
				if(s.charAt(c) == 'a'+r) {
					dp[r][c] = c+1;
				} else {
					dp[r][c] = dp[r][c+1];
				}
			}
		}

		// find the number of valid substrings, starting
		// from each letter of s
		long ans = 0;
		for(int start = 0; start < s.length(); ++start) {
			int end = start;
			for(int currT = 0; currT < t.length(); ++currT) {
				end = dp[t.charAt(currT)-'a'][end];
				if(end == -1) {
					break;
				}
			}
			
			if(end == -1) {
				break;
			}
			ans += s.length() - end + 1;
		}
		
		System.out.println(ans);
	}
}