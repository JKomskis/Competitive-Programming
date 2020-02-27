import java.util.*;

public class CF778A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String t = in.next();
		String p = in.next();
		int[] removeOrder = new int[t.length()+1];
		int[] numberRemoved = new int[t.length()+1];
		
		for(int i = 0; i < t.length(); ++i) {
			int num = in.nextInt();
			removeOrder[i] = num;
			numberRemoved[num] = i;
		}
		
		int ans = 0;
		int lo = 0;
		int hi = t.length() - p.length();
		while(lo < hi) {
			int mid = lo + (hi-lo)/2;
			
			int currP = 0;
			for(int i = 0; i < t.length() && currP < p.length(); ++i) {
				if(numberRemoved[i] > mid) {
					continue;
				}
				
				if(t.charAt(i) == p.charAt(currP)) {
					++currP;
				}
			}
			if(currP == p.length()) {
				ans = mid;
				lo = mid+1;
			} else {
				hi = mid-1;
			}
		}
		
		System.out.println(ans);
	}
}