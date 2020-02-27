import java.util.*;

public class baloni {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int dartsNeeded = 0;
		
		HashMap<Integer, Queue<Integer>> darts = new HashMap<>();
		
		for(int i = 0; i < n; ++i) {
			int currHeight = in.nextInt();
			
			Queue<Integer> queue = darts.get(currHeight);
			
			if(queue == null || queue.size() == 0 || queue.peek() > i) {
				++dartsNeeded;				
			} else {
				queue.poll();
			}
			
			//add to next lower queue
			if(currHeight != 1) {
				Queue<Integer> nextQueue = darts.get(currHeight-1);
				if(nextQueue == null) {
					nextQueue = new LinkedList<>();
					darts.put(currHeight-1, nextQueue);
				}
				nextQueue.add(i+1);
			}
		}
		
		System.out.println(dartsNeeded);
	}
}