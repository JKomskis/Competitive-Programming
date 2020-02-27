import java.util.*;

public class I {
	public static int[] dx = {-1, 0, 0, 1};
	public static int[] dy = {0, -1, 1, 0};
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		while(in.hasNext()) {
			int rows = in.nextInt();
			int cols = in.nextInt();
			
			char[][] map = new char[rows][cols];
			for(int r = 0; r < rows; ++r) {
				map[r] = in.next().toCharArray();
			}
			
			boolean[][] visited = new boolean[rows][cols];
			int numIslands = 0;
			for(int r = 0; r < rows; ++r) {
				for(int c = 0; c < cols; ++c) {
					if(map[r][c] == 'L' && !visited[r][c]) {
						visit(r, c, visited, map);
						++numIslands;
					}
				}
			}
			
			System.out.println(numIslands);
		}
	}
	
	public static void visit(int r, int c, boolean[][] visited, char[][] map) {
		visited[r][c] = true;
		for(int i = 0; i < dx.length; ++i) {
			int newX = r + dx[i];
			int newY = c + dy[i];
			if(newX < 0 || newX >= map.length || newY < 0 || newY >= map[0].length) continue;
			if((map[newX][newY] == 'L' || map[newX][newY] == 'C') && !visited[newX][newY]) {
				visit(newX, newY, visited, map);
			}
		}
	}

}
