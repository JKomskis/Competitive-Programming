import java.util.*;
import java.io.*;

public class RPLB {
	public static void main(String[] args) {
		FastScanner in = new FastScanner();
		PrintWriter out = new PrintWriter(System.out);
		
		int cases = in.nextInt();
		int scenario = 1;
		while(cases-- > 0) {
			int numBushes = in.nextInt();
			int maxBerries = in.nextInt();
			int[] bushes = new int[numBushes+2];
			for(int i = 2; i < numBushes+2; ++i) {
				bushes[i] = in.nextInt();
			}
			
			int[][] dp = new int[numBushes+2][maxBerries+1];
			
			for(int bush = 2; bush < dp.length; ++bush) {
				for(int berry = 1; berry < dp[0].length; ++berry) {
					if(berry < bushes[bush]) {
						dp[bush][berry] = dp[bush-1][berry];
					} else {					
						dp[bush][berry] = Math.max(dp[bush-1][berry], dp[bush-2][berry-bushes[bush]] + bushes[bush]);
					}
				}
			}
			
			/*for(int i = 0; i < dp.length; ++i) {
				for(int j = 0; j < dp[0].length; ++j) {
					System.out.print(dp[i][j] + " ");
				}
				System.out.println();
			}*/
			
			out.println("Scenario #" + scenario++ + ": " + dp[numBushes+1][maxBerries]);
		}
		out.close();
	}
}

class FastScanner  {
	BufferedReader br;
	StringTokenizer st;
	public FastScanner(Reader in) {
		br = new BufferedReader(in);
	}
	public FastScanner() {
		this(new InputStreamReader(System.in));
	}
	String next() {
		while (st == null || !st.hasMoreElements()) {
			try {
				st = new StringTokenizer(br.readLine());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return st.nextToken();
	}
	int nextInt() {
		return Integer.parseInt(next());
	}
	long nextLong() {
		return Long.parseLong(next());
	}
	double nextDouble() {
		return Double.parseDouble(next());
	}
	String readNextLine() {
		String str = "";
		try {
			str = br.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return str;
	}
	int[] readIntArray(int n) {
		int[] a = new int[n];
		for (int idx = 0; idx < n; idx++) {
			a[idx] = nextInt();
		}
		return a;
	}
	long[] readLongArray(int n) {
		long[] a = new long[n];
		for (int idx = 0; idx < n; idx++) {
			a[idx] = nextLong();
		}
		return a;
	}
}