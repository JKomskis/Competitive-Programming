import java.util.*;

public class hammingellipses {
	static int alphabetSymbols;
	static int wordLength;
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		alphabetSymbols = in.nextInt();
		wordLength = in.nextInt();
		int distance = in.nextInt();
		
		String num1 = in.next();
		String num2 = in.next();
		
		System.out.println(getPoints(num1, num2, 0, distance, 1));
	}
	
	public static long getPoints(String num1, String num2, int currPos, int distanceRemaining, long partialProduct) {
		if(distanceRemaining < 0 || partialProduct == 0) return 0;
		//System.out.println(currPos + " " + distanceRemaining + " " + partialProduct + " " + possibilities);
		if(currPos == wordLength) {
			if(distanceRemaining == 0) {
				//System.out.println("adding");
				return partialProduct;
			} else {
				return 0;
			}
		}
		
		long total = 0;
		if(num1.charAt(currPos) == num2.charAt(currPos)) {
			total += getPoints(num1, num2, currPos+1, distanceRemaining, partialProduct);
			total += getPoints(num1, num2, currPos+1, distanceRemaining - 2, partialProduct * (alphabetSymbols - 1));
		} else {
			total += getPoints(num1, num2, currPos+1, distanceRemaining - 1, partialProduct * 2);
			total += getPoints(num1, num2, currPos+1, distanceRemaining - 2, partialProduct * (alphabetSymbols - 2));
		}
		
		return total;
	}
}