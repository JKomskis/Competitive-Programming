import java.util.*;
import java.io.*;

public class K {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		PrintWriter out = new PrintWriter(System.out);
		
		int paint = in.nextInt();
		int[] costs = new int[10];
		costs[0] = Integer.MAX_VALUE;
		int minCost = Integer.MAX_VALUE;
		for(int i = 1; i < costs.length; ++i) {
			costs[i] = in.nextInt();
			minCost = Math.min(minCost, costs[i]);
		}
		
		//System.out.println(minCost);
		int[][] dp = new int[paint+1][10];
		for(int p = minCost; p < paint+1; ++p) {
			for(int currDigit = 9; currDigit > 0; --currDigit) {
				if(p - costs[currDigit] >= 0) {
					int[] temp = new int[10];
					System.arraycopy(dp[p-costs[currDigit]], 0, temp, 0, temp.length);
					temp[currDigit] += 1;
					if(compareArr(temp, dp[p]) > 0) {
						System.arraycopy(temp, 0, dp[p], 0, temp.length);
					}
				}
				
			}
			
			/*System.out.println();
			for(int r = 0; r < dp.length; ++r) {
					for(int c = 0; c < dp[0].length; ++c) {
							System.out.print(dp[r][c] + " ");
					}
					System.out.println();
			}
			System.out.println();*/
			
		}
		
		boolean enough = false;
		for(int i = 9; i > 0; --i) {
			for(int j = dp[paint][i]; j > 0; --j) {
				out.print(i);
				enough = true;
			}
		}
		if(enough)
			out.println();
		else
			out.println("-1");
		
		out.flush();
	}
	
	public static int compareArr(int[] a1, int[] a2) {
		int a1D = 0;
		int a2D = 0;
		for(int i = 1; i < a1.length; ++i) {
			a1D += a1[i];
			a2D += a2[i];
		}
		if(a1D > a2D) {
			return 1;
		} else if(a2D > a1D) {
			return -1;
		}
		
		for(int digit = 9; digit > 0; --digit) {
			if(a1[digit] > a2[digit]) {
				return 1;
			} else if (a1[digit] < a2[digit]) {
				return -1;
			}
		}
		return 0;
	}
}