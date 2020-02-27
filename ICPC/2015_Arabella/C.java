import java.util.*;

public class C{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int cases = in.nextInt();
		for(; cases > 0; --cases){
			int totalMem = in.nextInt();
			int appSize = in.nextInt();
			int numApps = in.nextInt();
			int totalUsed = 0;
			PriorityQueue<Integer> q = new PriorityQueue<Integer>(numApps, Collections.reverseOrder());
			int size;
			for(int i = 1; i <= numApps; ++i){
				size = in.nextInt();
				q.add(size);
				totalUsed += size;
			}
			//System.out.println(q.peek());
			int numRemove = 0;
			while(totalMem-totalUsed < appSize){
				size = q.poll();
				totalUsed -= size;
				++numRemove;
			}
			System.out.println(numRemove);
		}
		
	}
	
}