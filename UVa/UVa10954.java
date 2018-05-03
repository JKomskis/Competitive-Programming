import java.util.*;

public class UVA10954{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int N = in.nextInt();
		while(N != 0){
			PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
			for(int i = 0; i < N; ++i){
				queue.add(in.nextInt());
			}
			int totalCost = 0;
			while(queue.size() != 1){
				int n1 = queue.poll();
				int n2 = queue.poll();
				int cost = n1+n2;
				totalCost += cost;
				queue.add(cost);
			}
			System.out.println(totalCost);
			N = in.nextInt();
		}
	}

}