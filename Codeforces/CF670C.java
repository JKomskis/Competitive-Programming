import java.util.*;

public class CF670C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		HashMap<Integer, Integer> numSpeak = new HashMap<>();
		for(int i = 0; i < n; ++i) {
			int lang = in.nextInt();
			numSpeak.put(lang, numSpeak.getOrDefault(lang, 0)+1);
		}
		
		int m = in.nextInt();
		int[] movieAud = new int[m];
		int[] movieSub = new int[m];
		for(int i = 0; i < m; ++i) {
			movieAud[i] = in.nextInt();
		}
		for(int i = 0; i < m; ++i) {
			movieSub[i] = in.nextInt();
		}
		
		int bestMovie = 0;
		int score = Integer.MIN_VALUE;
		int subScore = Integer.MIN_VALUE;
		for(int i = 0; i < m; ++i) {
			int mScore = numSpeak.getOrDefault(movieAud[i], 0);
			int mSubScore = numSpeak.getOrDefault(movieSub[i], 0);
			if(mScore > score || (mScore == score && mSubScore > subScore)) {
				bestMovie = i;
				score = mScore;
				subScore = mSubScore;
			}
		}
		
		System.out.println(bestMovie+1);
	}
}