import java.util.*;

public class UVa750 {
	static int solnNumber = 1;
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		
		while(cases --> 0) {
			System.out.println("SOLN       COLUMN");
			System.out.println(" #      1 2 3 4 5 6 7 8");
			System.out.println();
			
			int startRow = in.nextInt()-1;
			int startCol = in.nextInt()-1;
			solnNumber= 1;
			
			boolean[][] legalPlace = new boolean[8][8];
			for(int r = 0; r < 8; ++r) {
				for(int c = 0; c < 8; ++c) {
					legalPlace[r][c] = true;
				}
			}
			
			int[] board = new int[8];
			updateBoard(startRow, startCol, legalPlace, board);
			legalPlace[startRow][startCol] = true;
			for(int i = 0; i < 8; ++i) {
				boolean[][] legalPlaceCopy = new boolean[8][];
				for(int j = 0; j < 8; ++j) {
					legalPlaceCopy[j] = legalPlace[j].clone();
				}
				if(legalPlaceCopy[i][0])
					doPlace(i, 0, legalPlaceCopy, board);
			}
			
			if(cases != 0)
				System.out.println();
		}
	}
	
	public static void doPlace(int row, int col, boolean[][] legalPlace, int[] placedQueens) {
		updateBoard(row, col, legalPlace, placedQueens);
		
		for(int i = 0; col != 7 && i < 8; ++i) {
			if(legalPlace[i][col+1]) {
				
				boolean[][] legalPlaceCopy = new boolean[8][];
				for(int j = 0; j < 8; ++j) {
					legalPlaceCopy[j] = legalPlace[j].clone();
				}
				
				doPlace(i, col+1, legalPlaceCopy, placedQueens.clone());
			}
		}

		if(col == 7) {
			if(solnNumber < 10)
				System.out.print(" ");
			System.out.print(solnNumber++ + "      ");
			for(int i = 0; i < 7; ++i) {
				System.out.print( (placedQueens[i]+1) + " ");
			}
			System.out.print( (placedQueens[7]+1));
			System.out.println();
		}
	}
	
	public static boolean updateBoard(int row, int col, boolean[][] legalPlace, int[] placedQueens) {
		if(!legalPlace[row][col]) {
			return false;
		}
		
		placedQueens[col] = row;
		
		for(int i = 0; i < 8; ++i) {
			legalPlace[row][i] = false;
			legalPlace[i][col] = false;
		}
		for(int i = 1; row-i >= 0 && col-i >= 0; ++i) {
			legalPlace[row-i][col-i] = false;
		}
		for(int i = 1; row-i >= 0 && col+i < 8; ++i) {
			legalPlace[row-i][col+i] = false;
		}
		for(int i = 1; row+i < 8 && col-i >= 0; ++i) {
			legalPlace[row+i][col-i] = false;
		}
		for(int i = 1; row+i < 8 && col+i < 8; ++i) {
			legalPlace[row+i][col+i] = false;
		}
		
		return true;
	}
}