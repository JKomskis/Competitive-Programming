import java.util.*;

public class UVa10721 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		for(int a = 0; a < 51; ++a) {
			for(int b = 0; b < 51; ++b) {
				for(int c = 0; c < 51; ++c) {
					for(int d = 0; d < 51; ++d) {
						memo[a][b][c][d] = -1;
					}
				}
			}
		}
		
		while(in.hasNext()) {
			int n = in.nextInt();
			int k = in.nextInt();
			int m = in.nextInt();
			
			System.out.println(solve(n-1, k-1, m, 1));
		}
	}
	
	public static long[][][][] memo = new long[51][51][51][51];

	public static long solve(int n, int k, int m, int currW) {
		if(currW > m) {
			return 0;
		}
		if(k < 0) {
			return 0;
		}
		if(n == 0) {
			if(k == 0) {
				return 1;
			} else {
				return 0;
			}
		}
		if(memo[n][k][m][currW] != -1) {
			return memo[n][k][m][currW];
		}
		
		long ans = 0;
		ans += solve(n-1, k, m, currW+1);
		ans += solve(n-1, k-1, m, 1);
		
		//System.out.println(n + " " + k + " " + m + " " + ans);
		
		return memo[n][k][m][currW] = ans;
	}
}