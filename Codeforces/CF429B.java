import java.util.*;

public class CF429B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int rows = in.nextInt();
		int cols = in.nextInt();
		int[][] gym = new int[rows][cols];
		
		for(int r = 0; r < rows; ++r) {
			for(int c = 0; c < cols; ++c) {
				gym[r][c] = in.nextInt();
			}
		}
		
		int[][] dpTL = new int[rows][cols];
		int[][] dpTR = new int[rows][cols];
		int[][] dpBL = new int[rows][cols];
		int[][] dpBR = new int[rows][cols];
		
		//Top left corner
		dpTL[0][0] = gym[0][0];
		for(int r = 1; r < rows; ++r) {
			dpTL[r][0] = dpTL[r-1][0] + gym[r][0];
		}
		for(int c = 1; c < cols; ++c) {
			dpTL[0][c] = dpTL[0][c-1] + gym[0][c];
		}
		for(int r = 1; r < rows; ++r) {
			for(int c = 1; c < cols; ++c) {
				dpTL[r][c] = Math.max(dpTL[r-1][c], dpTL[r][c-1]) + gym[r][c];
			}
		}
		
		//Top right corner
		dpTR[0][cols-1] = gym[0][cols-1];
		for(int r = 1; r < rows; ++r) {
			dpTR[r][cols-1] = dpTR[r-1][cols-1] + gym[r][cols-1];
		}
		for(int c = cols-2; c >= 0; --c) {
			dpTR[0][c] = dpTR[0][c+1] + gym[0][c];
		}
		for(int r = 1; r < rows; ++r) {
			for(int c = cols-2; c >= 0; --c) {
				dpTR[r][c] = Math.max(dpTR[r-1][c], dpTR[r][c+1]) + gym[r][c];
			}
		}
		
		//Bottom left corner
		dpBL[rows-1][0] = gym[rows-1][0];
		for(int r = rows-2; r >= 0; --r) {
			dpBL[r][0] = dpBL[r+1][0] + gym[r][0];
		}
		for(int c = 1; c < cols; ++c) {
			dpBL[rows-1][c] = dpBL[rows-1][c-1] + gym[rows-1][c];
		}
		for(int r = rows-2; r >= 0; --r) {
			for(int c = 1; c < cols; ++c) {
				dpBL[r][c] = Math.max(dpBL[r+1][c], dpBL[r][c-1]) + gym[r][c];
			}
		}
		
		//Bottom right corner
		dpBR[rows-1][cols-1] = gym[rows-1][cols-1];
		for(int r = rows-2; r >= 0; --r) {
			dpBR[r][cols-1] = dpBR[r+1][cols-1] + gym[r][cols-1];
		}
		for(int c = cols-2; c >= 0; --c) {
			dpBR[rows-1][c] = dpBR[rows-1][c+1] + gym[rows-1][c];
		}
		for(int r = rows-2; r >= 0; --r) {
			for(int c = cols-2; c >= 0; --c) {
				dpBR[r][c] = Math.max(dpBR[r+1][c], dpBR[r][c+1]) + gym[r][c];
			}
		}
		
		//try making each point the meet point
		int ans = 0;
		for(int r = 1; r < rows-1; ++r) {
			for(int c = 1; c < cols-1; ++c) {
				int option1 = dpTL[r][c-1] + dpBR[r][c+1] + dpBL[r+1][c] + dpTR[r-1][c];
				int option2 = dpTL[r-1][c] + dpBR[r+1][c] + dpBL[r][c-1] + dpTR[r][c+1];
				int localMax = Math.max(option1, option2);
				
				ans = Math.max(ans, localMax);
			}
		}
		
		System.out.println(ans);
	}
}