import java.util.*;

public class CF1106A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		char[][] arr = new char[n][n];
		
		for(int i = 0; i < n; ++i) {
			arr[i] = in.next().toCharArray();
		}
		
		int numCrosses = 0;
		int[] dx = new int[] {-1, -1, 1, 1};
		int[] dy = new int[] {-1, 1, -1, 1};
		for(int r = 1; r < n-1; ++r) {
			for(int c = 1; c < n-1; ++c) {
				if(arr[r][c] == '.') continue;
				boolean isCross = true;
				for(int p = 0; p < dx.length; ++p) {
					int newX = c + dx[p];
					int newY = r + dy[p];
					if(arr[newY][newX] == '.') {
						isCross = false;
						break;
					}
				}
				if(isCross) {
					++numCrosses;
				}
			}
		}
		System.out.println(numCrosses);
	}
}