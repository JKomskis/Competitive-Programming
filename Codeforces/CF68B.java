import java.util.*;

public class CF68B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		double k = in.nextInt();
		
		int[] energy = new int[n];
		for(int i = 0; i < n; ++i) {
			energy[i] = in.nextInt();
		}
		
		double lo = 0;
		double hi = 1000;
		double ans = lo;
		while(Math.abs(hi - lo) >= 0.0000000001) {
			double mid = lo + (hi-lo)/2;
			
			double excess = 0;
			double needed = 0;
			for(int i = 0; i < n; ++i) {
				if(energy[i] > mid) {
					excess += (energy[i] - mid)*(1 - k / 100);
				} else {
					needed += (mid - energy[i]);
				}
			}
			//System.out.println(mid + " " + excess + " " + needed);
			
			if(needed <= excess) {
				ans = mid;
				lo = mid;
			} else {
				hi = mid;
			}
		}
		
		System.out.println(ans);
	}
}