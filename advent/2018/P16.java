import java.util.*;

public class P16 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		Queue<Integer> queue = new LinkedList<>();
		while(in.hasNext()){
			queue.add(in.nextInt());
		}
			
		System.out.println(parseTree(queue));
		
	}
	
	public static int parseTree(Queue<Integer> queue) {
		int numChildren = queue.poll();
		int numMeta = queue.poll();
		
		int metaTotal = 0;
		int[] values = new int[numChildren];
		for(int i = 0; i < numChildren; ++i) {
			values[i] = parseTree(queue);
		}
		if(numChildren == 0) {
			for(int i = 0; i < numMeta; ++i) {
				metaTotal += queue.poll();
			}
		} else {
			for(int i = 0; i < numMeta; ++i) {
				int childNum = queue.poll()-1;
				if(childNum < numChildren) {
					metaTotal += values[childNum];
				}
			}
		}
		
		return metaTotal;
	}
}