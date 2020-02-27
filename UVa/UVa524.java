import java.util.*;

public class UVa524 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int c = 1;
		while(in.hasNext()) {
			int n = in.nextInt();
			
			System.out.println("Case " + c + ":");
			int[] ring = new int[n];
			boolean[] used = new boolean[n+1];
			ring[0] = 1;
			used[1] = true;
			solve(1, 2, ring, used);
			++c;
			if(in.hasNext()) {
				System.out.println();
			}
		}
	}
	
	public static void solve(int currIdx, int currNum, int[] ring, boolean[] used) {
		//System.out.println(currIdx);
		if(currIdx == ring.length && isPrime(ring[0] + ring[ring.length-1])) {
			System.out.print(ring[0]);
			for(int i = 1; i < ring.length; ++i) {
				System.out.print(" " + ring[i]);
			}
			System.out.println();
		}
		
		for(int i = 2; i <= ring.length; ++i) {
			if(!used[i] && isPrime(ring[currIdx-1] + i)) {
				//System.out.println(i);
				ring[currIdx] = i;
				used[i] = true;
				solve(currIdx+1, currNum, ring, used);
				used[i] = false;
			}
		}
	}
	
	public static boolean isPrime(int n) {
		for(int i = 2; i*i <= n; ++i) {
			if(n % i == 0) {
				return false;
			}
		}
		return true;
	}
}