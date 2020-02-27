import java.util.*;

public class CF189A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int length = in.nextInt();
		int a = in.nextInt();
		int b = in.nextInt();
		int c = in.nextInt();
		
		int[] maxRibbons = new int[length+1];
		//-1 represents an invalid state
		for(int i = 0; i < maxRibbons.length; ++i) maxRibbons[i] = -1;
		int[] validLengths = {a, b, c};
		//prime the dp by marking 0 as a valid state
		maxRibbons[0] = 0;
		
		for(int i = 1; i <= length; ++i) {
			
			for(int j = 0; j < validLengths.length; ++j) {
				int remainder = i - validLengths[j];
				if(remainder >= 0 && maxRibbons[remainder] != -1) {
					if(maxRibbons[remainder] + 1 > maxRibbons[i]) {
						maxRibbons[i] = maxRibbons[remainder] + 1;
					}
				}
			}
		}
		
		System.out.println(maxRibbons[length]);
	}
}