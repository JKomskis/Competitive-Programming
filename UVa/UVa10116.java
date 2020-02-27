import java.util.*;

public class UVa10116 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int rows = in.nextInt();
		int cols = in.nextInt();
		int startingCol = in.nextInt();
		
		while(!(rows == 0 && cols == 0 && startingCol == 0)) {
			char[][] grid = new char[rows][cols];
			int[][] stepNum = new int[rows][cols];
			for(int r = 0; r < rows; ++r) {
				String line = in.next();
				for(int c = 0; c < cols; ++c) {
					grid[r][c] = line.charAt(c);
					stepNum[r][c] = -1;
				}
			}
			
			int currRow = 0;
			int currCol = startingCol-1;
			stepNum[currRow][currCol] = 0;
			
			boolean done = false;
			while(!done) {
				int nextRow = currRow;
				int nextCol = currCol;
				
				switch(grid[currRow][currCol]) {
					case 'N':
						--nextRow;
						break;
					case 'E':
						++nextCol;
						break;
					case 'S':
						++nextRow;
						break;
					case 'W':
						--nextCol;
						break;
				}
				
				if(nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
					System.out.println((stepNum[currRow][currCol] + 1) + " step(s) to exit");
					done = true;
				} else if(stepNum[nextRow][nextCol] != -1) {
					System.out.println(stepNum[nextRow][nextCol] + " step(s) before a loop of " + (stepNum[currRow][currCol] + 1 - stepNum[nextRow][nextCol]) + " step(s)");
					done = true;
				} else {
					stepNum[nextRow][nextCol] = stepNum[currRow][currCol] + 1;
					currRow = nextRow;
					currCol = nextCol;
				}
			}
			
			rows = in.nextInt();
			cols = in.nextInt();
			startingCol = in.nextInt();
		}
	}
}