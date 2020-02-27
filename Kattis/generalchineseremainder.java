import java.util.*;

public class generalchineseremainder {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			long a = in.nextInt();
			long n = in.nextInt();
			long b = in.nextInt();
			long m = in.nextInt();
			
			long[] aa = {a, b};
			long[] mm = {n, m};
			
			long[] ans = chineseRemainder(aa, mm);
			if(ans[0] == Integer.MIN_VALUE) {
				System.out.println("no solution");
			} else {
				System.out.println(ans[0] + " " + ans[1]);
			}
		}
	}
	
	public static long[] extendedGcf(long a, long b) {
		if(b == 0){
			return new long[] {1, 0, a};
		} else {
			long[] recur = extendedGcf(b, a % b);
			return new long[] {recur[1], recur[0]-(a/b)*recur[1], recur[2]};
		}
	}
	
	public static long[] chineseRemainder(long[] a, long[] m) {
		long x = a[0];
		long lcm = m[0];
		
		for(int i = 1; i < a.length; ++i) {
			long[] gcf = extendedGcf(lcm, m[i]);
			if((x % gcf[2]) != (a[i] % gcf[2]))
				return new long[] {Integer.MIN_VALUE, Integer.MIN_VALUE};
			x = ( (x*gcf[1] % lcm) * (m[i]/gcf[2]) + (a[i] * gcf[0])%m[i] * lcm/gcf[2]);
			lcm = lcm * m[i] / gcf[2];
			x %= lcm;
		}
		if(x < 0)
			x += lcm;
		
		return new long[] {x, lcm};
	}
}