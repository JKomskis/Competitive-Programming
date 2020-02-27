import java.util.*;

public class CF474D {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		int k = in.nextInt();
		int[] start = new int[cases];
		int[] end = new int[cases];
		int maxEnd = 0;
		
		for(int i = 0; i < cases; ++i) {
			start[i] = in.nextInt();
			end[i] = in.nextInt();
			maxEnd = Math.max(maxEnd, end[i]);
		}
		
		long[] dp = new long[maxEnd+1];
		for(int i = 1; i < k; ++i) {
			dp[i] = 1;
		}
		dp[k] = 2;
		int gap = k-1;
		for(int i = k+1; i < dp.length; ++i) {
			dp[i] = dp[i-1] + dp[i-1-gap];
			
			if(dp[i] > 1000000007) {
				dp[i] %= 1000000007;
			}
		}
		
		long[] prefixSum = new long[maxEnd+1];
		for(int i = 1; i < prefixSum.length; ++i) {
			prefixSum[i] = dp[i] + prefixSum[i-1];
			
			if(prefixSum[i] > 1000000007) {
				prefixSum[i] %= 1000000007;
			}
		}
		
		for(int c = 0; c < cases; ++c) {
			long total = prefixSum[end[c]] - prefixSum[start[c]-1];
			
			if(total < 0) {
				total += 1000000007;
			}
			
			System.out.println(total);
		}
	}
}