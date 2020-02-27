import java.util.*;

class Node {
	public long val;
	public Node next;
	public Node prev;
	
	public Node(long val, Node next, Node prev) {
		this.val = val;
		this.next = next;
		this.prev = prev;
	}
}

public class P18 {
	public static void main(String[] args) {
		int numPlayers = 425;
		//long numPlayers = 9;
		long[] scores = new long[numPlayers];
		int numMarbles = 7084800;
		//long numMarbles = 25;
		
		Node head = new Node(0, null, null);
		head.next = head;
		head.prev = head;
		
		int currPlayer = 1;
		Node currMarblePos = head;
		for(int currMarble = 1; currMarble <= numMarbles; ++currMarble) {
			if(currMarble % 23 != 0) {
				Node nextPos = currMarblePos.next;
				Node temp = nextPos.next;
				nextPos.next = new Node(currMarble, temp, nextPos);
				temp.prev = nextPos.next;
				
				currMarblePos = nextPos.next;
			} else {
				//System.out.prlongln(currMarblePos.val);
				Node nextPos = currMarblePos;
				for(int i = 0; i < 7; ++i) {
					nextPos = nextPos.prev;
				}

				scores[currPlayer] += currMarble;
				scores[currPlayer] += nextPos.val;
				
				/*System.out.prlong(head.val + " ");
				Node temp = head.next;
				while(temp != head) {
					System.out.prlong(temp.val + " ");
					temp = temp.next;
				}
				System.out.prlongln();
				System.out.prlongln(nextPos.val);*/
				nextPos.prev.next = nextPos.next;
				nextPos.next.prev = nextPos.prev;
				
				currMarblePos = nextPos.next;

				nextPos.next = nextPos.prev = null;
				
				/*System.out.prlong(head.val + " ");
				temp = head.next;
				while(temp != head) {
					System.out.prlong(temp.val + " ");
					temp = temp.next;
				}
				System.out.prlongln();*/
			//System.out.prlongln(circle.get(nextPos));				
			}
			currPlayer = (currPlayer+1) % numPlayers;
		}
		
		long max = scores[0];
		for(long s: scores) {
			max = Math.max(max, s);
		}
		
		System.out.println(max);
	}

}