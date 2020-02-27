import java.util.*;

public class P22 {
	public static void main(String[] args) {
		int maxX = 0;
		int maxY = 0;
		int maxPower = Integer.MIN_VALUE;
		int maxSize = 0;
		
		for(int i = 1; i <= 300; ++i) {
			System.out.println(i);
			List<Integer> max = solveSquare(i);
			if(max.get(2) > maxPower) {
				maxX = max.get(0);
				maxY = max.get(1);
				maxPower = max.get(2);
				maxSize = i;
			}
		}
		
		System.out.println(maxX + "," + maxY + "," + maxSize);
		System.out.println(maxPower);		
	}
	
	public static List<Integer> solveSquare(int size) {		
		int maxX = 0;
		int maxY = 0;
		int maxPower = Integer.MIN_VALUE;
		
		for(int i = 1; i <= 301-size; ++i) {
			int totalPower = 0;
			
			for(int ii = i; ii <= size+i-1; ++ii) {
				for(int jj = 1; jj <= size; ++jj) {
					totalPower += calcPower(ii, jj);
				}
			}
			
			if(totalPower > maxPower) {
				maxPower = totalPower;
				maxX = i;
				maxY = 1;
			}
			
			for(int j = 2; j <= 301-size; ++j) {
				for(int k = i; k <= i-1+size; ++k) {
					totalPower -= calcPower(k,j-1);
					totalPower += calcPower(k, j-1+size);
				}
				
				if(totalPower > maxPower) {
					maxPower = totalPower;
					maxX = i;
					maxY = j;
				}
			}
		}
		
		return Arrays.asList(maxX, maxY, maxPower);
	}
	
	public static int calcPower(int i, int j){
		int serialNum = 5791;
		
		int cellPower = i+10;
		cellPower *= j;
		cellPower += serialNum;
		cellPower *= i+10;
		cellPower = (cellPower/100) % 10;
		cellPower -= 5;
		
		return cellPower;
	}

}