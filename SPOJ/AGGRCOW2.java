import java.util.*;

public class AGGRCOW2 {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases-- > 0) {
			int stalls = in.nextInt();
			int cows = in.nextInt();
			
			int[] stallLocs = new int[stalls];
			for(int i = 0; i < stalls; ++i) {
				stallLocs[i] = in.nextInt();
			}
			Arrays.sort(stallLocs);
			
			int lo = 1;
			int hi = stallLocs[stalls-1] - stallLocs[0];
			int lastWorking = 1;
			
			while(lo <= hi) {
				int mid = lo + (hi-lo)/2;
				int currLoc = stallLocs[0];
				int cowsLeft = cows - 1;
				for(int i = 1; cowsLeft > 0 && i < stalls; ++i) {
					if(stallLocs[i] >= currLoc + mid) {
						currLoc = stallLocs[i];
						--cowsLeft;
					}
				}
				
				if(cowsLeft == 0) {
					lastWorking = mid;
					lo = mid+1;
				} else {
					hi = mid-1;
				}
			
			}
			
			System.out.println(lastWorking);
		}
	}

}