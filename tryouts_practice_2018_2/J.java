import java.util.*;

public class J {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		
		while( in.hasNext() ) {
			String str = in.next();
			//System.out.println(str);
			for(int k = 1; k <= str.length(); ++k) {
				if(str.length() % k != 0) continue;
				
				//System.out.println(k);
				boolean periodic = true;
				int currPeriodChar = k-1;
				for(int currChar = k; currChar < str.length(); ++currChar) {
					if(str.charAt(currPeriodChar) != str.charAt(currChar)){
						periodic = false;
						break;
					}
					if((currChar+1) % k != 0) {
						currPeriodChar = (currPeriodChar + 1) % k;
					}
				}
				
				if(periodic) {
					System.out.println(k);
					break;
				}
			}
		}
		
	}
	
}