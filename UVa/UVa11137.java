import java.util.*;

public class UVa11137 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		for(int i = 0; i < 21; ++i) {
			coins[i] = (int)Math.pow(i+1, 3);
		}
		
		for(int i = 0; i < 21; ++i) {
			memo[0][i] = 1;
			memo[1][0] = 1;
		}
		solve(4500, 0);
		while(in.hasNext()) {
			System.out.println(solve(in.nextInt(), 0));
		}
	}
	
	public static int[] coins = new int[21];
	public static long[][] memo = new long[10000][21];

	public static long solve(int n, int idx) {
		//System.out.println("N: " + n);
		if(memo[n][idx] != 0) {
			return memo[n][idx];
		}
		
		long ans = 0;
		for(int i = idx; i < 21 && coins[i] <= n; ++i) {
			ans += solve(n-coins[i], i);
		}
		
		//System.out.println("N: " + n + " Ans: " + ans);
		return memo[n][idx] = ans;
	}
}