import java.util.*;

public class E {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n;
		while((n = in.nextInt()) != 0) {
			long totalCost = 0;
			PriorityQueue<Long> queue = new PriorityQueue<Long>(n);
			
			for(int i = 0; i < n; ++i) {
				queue.add(in.nextLong());
			}
			
			while(queue.size() != 1) {
				long sum = queue.poll() + queue.poll();
				totalCost += sum;
				queue.add(sum);
			}
			
			System.out.println(totalCost);
		}
	}
}