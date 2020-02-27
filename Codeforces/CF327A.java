import java.util.*;

public class CF327A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int[] nums = new int[n];
		int[] numOnes = new int[n+1];
		
		for(int i = 0; i < n; ++i) {
			nums[i] = in.nextInt();
			
			if(nums[i] == 1) {
				numOnes[i+1] = numOnes[i] + 1;
			} else {
				numOnes[i+1] = numOnes[i];
			}
		}
		
		int bestI = 0;
		int bestJ = 0;
		int bestScore = Integer.MIN_VALUE;
		for(int i = 1; i < n+1; ++i) {
			for(int j = i; j < n+1; ++j) {
				int onesInInterval = numOnes[j] - numOnes[i-1];
				int zerosInInterval = j-i+1 - onesInInterval;
				int score = zerosInInterval - onesInInterval;
				
				//System.out.println(i + " " + j + " " + onesInInterval + " " + zerosInInterval + " " + score);
				if(score > bestScore) {
					bestI = i;
					bestJ = j;
					bestScore = score;
				}
			}
		}
		
		//System.out.println(bestI + " " + bestJ);
		System.out.println(numOnes[n] + bestScore);
	}
}