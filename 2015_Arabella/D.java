import java.util.*;

public class D{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int cases = in.nextInt();
		int grid[][] = new int[9][9];
		case_:
		for(; cases > 0; --cases){
			for(int i = 0; i < 9; ++i){
				int line = in.nextInt();
				for(int j = 8; j >= 0; --j){
					grid[i][j] = line % 10;
					line /= 10;
				}
			}
			/*for(int line[] : grid){
				for(int n : line){
					System.out.print(n + " ");
				}
				System.out.println();
			}*/
			for(int i = 0; i < 9; ++i){
				int rowSum = 0;
				for(int j = 0; j < 9; ++j){
					rowSum += grid[i][j];
				}
				if(rowSum != 45){
					System.out.println("Invalid");
					continue case_;
				}
			}
			for(int i = 0; i < 9; ++i){
				int colSum = 0;
				for(int j = 0; j < 9; ++j){
					colSum += grid[j][i];
				}
				if(colSum != 45){
					System.out.println("Invalid");
					continue case_;
				}
			}
			
			int boxSum = 0;
			for(int i = 0; i <= 2; ++i){
				for(int j = 0; j <= 2; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			boxSum = 0;
			for(int i = 3; i <= 5; ++i){
				for(int j = 0; j <= 2; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			boxSum = 0;
			for(int i = 6; i <= 8; ++i){
				for(int j = 0; j <= 2; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			
			
			boxSum = 0;
			for(int i = 0; i <= 2; ++i){
				for(int j = 3; j <= 5; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			boxSum = 0;
			for(int i = 3; i <= 5; ++i){
				for(int j = 3; j <= 5; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			boxSum = 0;
			for(int i = 6; i <= 8; ++i){
				for(int j = 3; j <= 5; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			
			
			boxSum = 0;
			for(int i = 0; i <= 2; ++i){
				for(int j = 6; j <= 8; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			boxSum = 0;
			for(int i = 3; i <= 5; ++i){
				for(int j = 6; j <= 8; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			boxSum = 0;
			for(int i = 6; i <= 8; ++i){
				for(int j = 6; j <= 8; ++j){
					boxSum += grid[i][j];
				}
			}
			if(boxSum != 45){
				System.out.println("Invalid");
				continue case_;
			}
			
			System.out.println("Valid");
		}
		
	}
	
}