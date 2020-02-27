import java.util.*;

public class countingstars {
	public static int[] dx = {0, 0, -1, 1};
	public static int[] dy = {-1, 1, 0, 0 };

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int caseNum = 1;
		
		while(in.hasNext()) {
			int rows = in.nextInt();
			int cols = in.nextInt();
			char[][] sky = new char[rows][cols];
			
			for(int i = 0; i < rows; ++i) {
				sky[i] = in.next().toCharArray();
			}
			
			boolean[][] visited = new boolean[rows][cols];
			
			int numStars = 0;
			for(int r = 0; r < rows; ++r) {
				for(int c = 0; c < cols; ++c) {
					if(sky[r][c] == '-' && !visited[r][c]) {
						++numStars;
						dfs(r, c, sky, visited);
					}
				}
			}
			System.out.println("Case " + caseNum++ + ": " + numStars);
		}
	}
	
	public static void dfs(int r, int c, char[][] sky, boolean[][] visited) {
		visited[r][c] = true;
		for(int i = 0; i < dx.length; ++i) {
			int newX = r+dx[i];
			int newY = c+dy[i];
			if(newX >= 0 && newX < sky.length && newY >= 0 && newY < sky[0].length && sky[newX][newY] == '-' && !visited[newX][newY]) {
				dfs(newX, newY, sky, visited);
			}
		}
	}
}