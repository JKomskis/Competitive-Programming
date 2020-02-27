import java.util.*;

public class B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int oneRow = 0;
		int oneCol = 0;
		for(int r = 0; r < 5; ++r) {
			for(int c = 0; c < 5; ++c) {
				int currInt = in.nextInt();
				if(currInt == 1) {
					oneRow = r;
					oneCol = c;
					break;
				}
			}
		}
		
		int moves = Math.abs(oneRow - 2) + Math.abs(oneCol - 2);
		System.out.println(moves);
	}
}