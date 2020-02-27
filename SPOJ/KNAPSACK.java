import java.util.*;

public class KNAPSACK{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int s = in.nextInt();
		int n = in.nextInt();
		int[] weight = new int[n+1];
		int[] value = new int[n+1];
		int[][] dp = new int[n+1][s+1];
		for(int i = 1; i < n+1; ++i){
			weight[i] = in.nextInt();
			value[i] = in.nextInt();
		}
		/*for(int i = 0; i < n+1; ++i){
			dp[i][0] = 0;
		}
		for(int i = 0; i < s+1; ++i){
			dp[0][i] = 0;
		}*/
		for(int r = 1; r < n+1; ++r){
			for(int c = 1; c < s+1; ++c){
				//System.out.println("r: " + r + " c: " + c);
				if(weight[r] > c){
					dp[r][c] = dp[r-1][c];
				} else {
					//System.out.println(value[r]+dp[r][c-weight[r]]);
					//System.out.println(dp[r-1][c]);
					if(value[r] + dp[r-1][c-weight[r]] > dp[r-1][c]){
						dp[r][c] = value[r] + dp[r-1][c-weight[r]];
					} else {
						dp[r][c] = dp[r-1][c];
					}
				}
				/*for(int i = 0; i < n+1; ++i){
					for(int j = 0; j < s+1; ++j){
						System.out.print(dp[i][j] + " ");
					}
					System.out.println();
				}
				System.out.println();*/
			}
		}
		System.out.println(dp[n][s]);
	}
}