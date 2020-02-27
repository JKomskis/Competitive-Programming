import java.util.*;

public class gettowork {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		for(int c = 1; c <= cases; ++c) {
			int towns = in.nextInt();
			int homeTown = in.nextInt();
			
			int employees = in.nextInt();
			int[][] capacity = new int[towns+1][7];
			int[] needed = new int[towns+1];
			for(int i = 0; i < employees; ++i) {
				int town = in.nextInt();
				int canTake = in.nextInt();
				
				++needed[town];
				++capacity[town][canTake];
			}
			needed[homeTown] = 0;
			
			System.out.print("Case #" + c + ": ");
			int[] carsNeeded = new int[towns+1];
			boolean possible = true;
			
			for(int t = 1; t < towns+1; ++t) {
				int carsNeededTown = 0;
				for(int cap = 6; cap > 0; --cap) {
					while(capacity[t][cap] > 0) {
						if(needed[t] <= 0) break;
						
						needed[t] -= cap;
						--capacity[t][cap];
						++carsNeededTown;
					}
				}
				
				if(needed[t] > 0) {
					System.out.println("IMPOSSIBLE");
					possible = false;
					break;
				} else {
					carsNeeded[t] = carsNeededTown;
				}
			}
			
			if(possible) {
				for(int i = 1; i < towns; ++i) {
					System.out.print(carsNeeded[i] + " ");
				}
				System.out.println(carsNeeded[towns]);
			}
		}

	}
}