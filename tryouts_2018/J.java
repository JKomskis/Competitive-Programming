import java.util.*;

public class J {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int pages = in.nextInt();
		int sorts = in.nextInt();
		int[] order = new int[pages+1];
		
		for(int i = 1; i <= pages; ++i) {
			order[i] = in.nextInt();
		}
		
		for(int s = 0; s < sorts; ++s) {
			int startPage = in.nextInt();
			int endPage = in.nextInt();
			int interested = in.nextInt();
			int interestedPageNum = 0;
			
			PriorityQueue<Integer> pq;
			if(interested > startPage + (endPage - startPage)/2) {
				pq = new PriorityQueue<Integer>(Collections.reverseOrder());
				interestedPageNum = endPage-interested + 1;
			} else {
				pq = new PriorityQueue<Integer>();
				interestedPageNum = interested - startPage + 1;
			}
			
			for(int p = startPage; p <= endPage; ++p) {
				pq.add(order[p]);
			}
			
			//System.out.println(interested + " " + order[interested] + " " + interestedPageNum);
			//System.out.println(pq);
			boolean good = true;
			for(int i = 1; i < interestedPageNum; ++i) {
				int currPage = pq.poll();
				if(currPage == order[interested]){
					good = false;
					break;
				}
			}
			System.out.println( (good && pq.poll() == order[interested])?"Yes":"No" );
		}
	}
}