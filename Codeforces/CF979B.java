import java.util.*;

public class CF979B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int turns = in.nextInt();
		int[] mostCommon = new int[3];
		int ribbonLength = 0;
		
		for(int p = 0; p < mostCommon.length; ++p) {
			String ribbon = in.next();
			ribbonLength = ribbon.length();
			HashMap<Character, Integer> charFreq = new HashMap<>();

			for(int i = 0; i < ribbon.length(); ++i) {
				charFreq.put(ribbon.charAt(i), charFreq.getOrDefault(ribbon.charAt(i), 0) + 1);
			}
			for(Map.Entry<Character, Integer> entry: charFreq.entrySet()) {
				mostCommon[p] = Math.max(mostCommon[p], entry.getValue());
			}
		}
		
		int[] finalScore = new int[3];
		for(int i = 0; i < finalScore.length; ++i) {
			if(turns == 1) {
				if(mostCommon[i] == ribbonLength) {
					finalScore[i] = mostCommon[i] - 1;
				} else {
					finalScore[i] = mostCommon[i] + 1;
				}
			} else {
				finalScore[i] = mostCommon[i] + turns;
				finalScore[i] = Math.min(finalScore[i], ribbonLength);
			}
		}
		
		if( (finalScore[0] == finalScore[1] && finalScore[0] == finalScore[2] && finalScore[1] == finalScore[2])
				|| (finalScore[0] == finalScore[1] && finalScore[0] > finalScore[2])
				|| (finalScore[0] == finalScore[2] && finalScore[0] > finalScore[1])
				|| (finalScore[1] == finalScore[2] && finalScore[1] > finalScore[0])) {
			System.out.println("Draw");
		} else if(finalScore[0] > finalScore[1] && finalScore[0] > finalScore[2]) {
			System.out.println("Kuro");
		} else if(finalScore[1] > finalScore[0] && finalScore[1] > finalScore[2]) {
			System.out.println("Shiro");
		} else if(finalScore[2] > finalScore[0] && finalScore[2] > finalScore[1]) {
			System.out.println("Katie");
		}
	}
}