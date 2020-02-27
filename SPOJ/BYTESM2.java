import java.util.*;
import java.io.*;

public class BYTESM2 {
	public static void main(String[] args) {
		FastReader in = new FastReader();
		
		int cases = in.nextInt();
		while(cases --> 0) {
			int rows = in.nextInt();
			int cols = in.nextInt();
			
			int[][] stones = new int[rows][cols];
			for(int r = 0; r < rows; ++r) {
				for(int c = 0; c < cols; ++c) {
					stones[r][c] = in.nextInt();
				}
			}
			
			int[][] dp = new int[rows][cols];			
			for(int c = 0; c < stones[0].length; ++c) {
				dp[0][c] = stones[0][c];
			}
			for(int r = 1; r < rows; ++r) {
				for(int c = 0; c < cols; ++c) {
					int max = dp[r-1][c];
					if(c != 0) {
						max = Math.max(max, dp[r-1][c-1]);
					}
					if(c != cols-1) {
						max = Math.max(max, dp[r-1][c+1]);
					}
					dp[r][c] = max + stones[r][c];
				}
			}
			
			int ans = dp[rows-1][0];
			for(int c = 1; c < cols; ++c) {
				ans = Math.max(ans, dp[rows-1][c]);
			}
			
			System.out.println(ans);
		}
	}
}

class FastReader 
{ 
	BufferedReader br; 
	StringTokenizer st; 

	public FastReader() 
	{ 
		br = new BufferedReader(new
				 InputStreamReader(System.in)); 
	} 

	String next() 
	{ 
		while (st == null || !st.hasMoreElements()) 
		{ 
			try
			{ 
				st = new StringTokenizer(br.readLine()); 
			} 
			catch (IOException  e) 
			{ 
				e.printStackTrace(); 
			} 
		} 
		return st.nextToken(); 
	} 

	int nextInt() 
	{ 
		return Integer.parseInt(next()); 
	} 

	long nextLong() 
	{ 
		return Long.parseLong(next()); 
	} 

	double nextDouble() 
	{ 
		return Double.parseDouble(next()); 
	} 

	String nextLine() 
	{ 
		String str = ""; 
		try
		{ 
			str = br.readLine(); 
		} 
		catch (IOException e) 
		{ 
			e.printStackTrace(); 
		} 
		return str; 
	} 
} 