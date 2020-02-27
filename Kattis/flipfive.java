import java.util.*;

public class flipfive {
	static int[] flips = {0b110100000, 0b111010000, 0b011001000, 0b100110100, 0b010111010, 0b001011001, 0b000100110, 0b000010111, 0b000001011};
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		HashMap<Integer, Integer> map = new HashMap<>();
		Queue<Integer> queue = new LinkedList<>();
		queue.add(0b000000000);
		int currSteps = 0;
		while(map.size() != 512) {
			Queue<Integer> newQueue = new LinkedList<>();
			while(!queue.isEmpty()) {
				int boardState = queue.poll();
				if(!map.containsKey(boardState)) {
					map.put(boardState, currSteps);
				}
				for(int i = 0; i < 9; ++i) {
					int newBoardState = boardState ^ flips[i];
					if(!map.containsKey(newBoardState)) {
						newQueue.add(newBoardState);
					}
				}
			}
			
			queue = newQueue;
			++currSteps;
			
		}
		
		int cases = in.nextInt();
		while(cases --> 0) {
			String board = in.next() + in.next() + in.next();
			
			int boardState = 0;
			for(int i = 0; i < 9; ++i) {
				if(board.charAt(i) == '*') {
					boardState |= (1 << (8-i));
				}
			}
			
			System.out.println(map.get(boardState));
		}
	}
}