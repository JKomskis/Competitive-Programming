import java.util.*;

public class CF670D2{
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numI = in.nextInt();
		long numPowder = in.nextInt();
		long[] ingredients = new long[numI];
		long[] available = new long[numI];
		
		for(int i = 0; i < ingredients.length; ++i) {
			ingredients[i] = in.nextInt();
		}
		for(int i = 0; i < available.length; ++i) {
			available[i] = in.nextInt();
		}
		
		int lo = 0;
		int hi = 2000000000;
		
		int ans = 0;
		while(lo <= hi) {
			int mid = lo + (hi-lo)/2;
			long powderLeft = numPowder;
			for(int i = 0; i < numI; ++i) {
				long needed = ingredients[i] * mid;
				//System.out.println(needed + " " + available[i]);
				if(needed > available[i]) {
					powderLeft -= (needed - available[i]);
				}
				if(powderLeft < 0) break;
			}
			//System.out.println(powderLeft);
			
			if(powderLeft < 0) {
				hi = mid-1;
			} else {
				ans = mid;
				lo = mid+1;
			}
		}
		
		System.out.println(ans);
	}
}