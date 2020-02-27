import java.util.*;

public class P17 {
	public static void main(String[] args) {
		int numPlayers = 425;
		int[] scores = new int[numPlayers];
		int numMarbles = 70848;
		
		List<Integer> circle = new ArrayList<>();
		circle.add(0);
		
		int currPlayer = 1;
		int currMarblePos = 0;
		for(int currMarble = 1; currMarble <= numMarbles; ++currMarble) {
			if(currMarble % 23 != 0) {
				int nextPos = (currMarblePos + 1) % circle.size();
				circle.add(nextPos+1, currMarble);
				currMarblePos = nextPos+1;
			} else {
				//System.out.println(circle.get(currMarblePos));
				int nextPos = currMarblePos - 7;
				if(nextPos < 0) { nextPos += circle.size(); }
				scores[currPlayer] += currMarble;
				scores[currPlayer] += circle.get(nextPos);
				//System.out.println(circle);
				//System.out.println(circle.get(nextPos));
				circle.remove(nextPos);
				currMarblePos = nextPos;
				//System.out.println(circle.get(nextPos));				
			}
			currPlayer = (currPlayer+1) % numPlayers;
		}
		
		int max = scores[0];
		for(int s: scores) {
			max = Math.max(max, s);
		}
		
		System.out.println(max);
	}

}