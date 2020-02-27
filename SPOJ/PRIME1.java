import java.util.*;
import java.io.*;

public class PRIME1 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		HashSet<Long> primeNumbers = new HashSet<>();
		primeNumbers.add(2l);
		HashSet<Long> compositeNumbers = new HashSet<>();
		int cases = in.nextInt();
		compositeNumbers.add(1l);
		
		while(cases --> 0) {
			long lower = in.nextLong();
			long upper = in.nextLong();
			
			for(long curr = lower; curr <= upper; ++curr) {
				if(curr > 2 && (curr & 1) == 0) continue;
				
				if(primeNumbers.contains(curr)) {
					System.out.println(curr);
					continue;
				} else if (compositeNumbers.contains(curr)) {
					continue;
				}
				
				long sqrt = (int)Math.sqrt(curr);
				for(int i = 2; i <= sqrt + 1; ++i) {
					if(curr % i == 0) {
						compositeNumbers.add(curr);
						break;
					}
					
					if(i == sqrt + 1) {
						System.out.println(curr);
						primeNumbers.add(curr);
					}
				}
			}
			
			if(cases != 0) System.out.println();
		}
	}
}