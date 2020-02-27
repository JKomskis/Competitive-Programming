import java.util.*;

public class narrowartgallery {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int rows = in.nextInt();
		int k = in.nextInt();
		
		int[][] gallery = new int[rows][2];
		int totalValue = 0;
		
		for(int r = 0; r < rows; ++r) {
			gallery[r][0] = in.nextInt();
			gallery[r][1] = in.nextInt();
			totalValue += gallery[r][0] + gallery[r][1];
		}
		
		if(k == 0) {
			System.out.println(totalValue);
			return;
		}
		
		int[][][] dp = new int[rows][k+1][3];
		for(int r = 0; r < rows; ++r) {
			for(int j = 0; j < k+1; ++j) {
					dp[r][j][0] = Integer.MAX_VALUE;
					dp[r][j][1] = Integer.MAX_VALUE;
					dp[r][j][2] = Integer.MAX_VALUE;
			}
		}
		
		dp[0][0][0] = 0;
		dp[0][1][1] = gallery[0][0];
		dp[0][1][2] = gallery[0][1];
		int kBound = Math.min(k, 2);
		for(int r = 1; r < rows; ++r) {
			dp[r][0][0] = 0;
			for(int currK = 1; currK <= kBound; ++currK) {
				dp[r][currK][0] = Math.min( Math.min(dp[r-1][currK][0], dp[r-1][currK][1]), dp[r-1][currK][2]);
				dp[r][currK][1] = Math.min( dp[r-1][currK-1][0], dp[r-1][currK-1][1] ) + gallery[r][0];
				dp[r][currK][2] = Math.min( dp[r-1][currK-1][0], dp[r-1][currK-1][2] ) + gallery[r][1];
				
			}
			if(kBound < k) ++kBound;
		}
		
		/*System.out.println(totalValue);
		for(int r = 0; r < rows; ++r) {
			System.out.println("r = " + r + ":");
			for(int o = 0; o < 3; ++o) {
				for(int currK = 0; currK < k+1; ++currK) {
					System.out.print(dp[r][currK][o] + " ");
				}
				System.out.println();
			}
			System.out.println();
		}*/
		
		int min = Math.min( Math.min( dp[rows-1][k][0], dp[rows-1][k][1] ), dp[rows-1][k][2] );
		System.out.println(totalValue - min);
	}
}