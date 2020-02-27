import java.util.*;

public class aboveaverage {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			int people = in.nextInt();
			int[] scores = new int[people];
			double mean = 0;
			for(int i = 0; i < scores.length; ++i) {
				scores[i] = in.nextInt();
				mean += scores[i];
			}
			
			mean /= people;			
			double numAboveAverage = 0;
			for(int i = 0; i < scores.length; ++i) {
				if(scores[i] > mean) {
					++numAboveAverage;
				}
			}
			System.out.printf("%.3f%%%n", numAboveAverage/people*100);
		}
	}
}