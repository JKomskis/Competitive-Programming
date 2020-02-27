import java.util.*;

public class mountainscenes {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int w = in.nextInt();
		int h = in.nextInt();
		
		long[][] dp = new long[w+1][n+1];
		for(int i = 0; i < n+1; ++i) {
			//dp[0][i] = Math.min(i, h) + 1;
			dp[0][i] = 1;
		}
		for(int i = 0; i < w+1; ++i) {
			dp[i][0] = 1;
		}
		
		for(int r = 1; r < w+1; ++r) {
			int i = 0;
			for(i = 1; i < n+1; ++i) {
				/*for(int taken = 0; taken <= i; ++taken) {
					dp[r][i] += (Math.min(taken, h) + 1) * dp[r-1][i-taken];
				}*/
				//if(i > (r+1)*h) break;
				
				dp[r][i] = dp[r-1][i] + dp[r][i-1];
				//System.out.println(r + " " + i + " " + dp[r-1][i] + " " + dp[r][i-1] + " "  + dp[r][i]);
				if(i > h) {
					dp[r][i] -= dp[r-1][i-h-1];
				}
				if(dp[r][i] < 0) {
					dp[r][i] += 1000000007;
				}
				if(dp[r][i] >= 1000000007) {
					dp[r][i] %= 1000000007;
				}
				
				
				
				/*for(int j = i; j >= 0 && i-j <= h; --j) {
					dp[r][i] += dp[r-1][j];
				}*/
			}
		}
		
		/*for(int r = 0; r < w+1; ++r) {
			for(int i = 0; i < n+1; ++i) {
				System.out.print(dp[r][i] + " ");
			}
			System.out.println();
		}*/
		
		int numDisallowed = Math.min(n/w, h) + 1;
		System.out.println(dp[w][n] - numDisallowed);
	}
}