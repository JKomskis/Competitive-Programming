import java.util.*;

public class A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		while(in.hasNext()) {
			int rows = in.nextInt();
			int cols = in.nextInt();
			
			Node[] matrix = new Node[cols];
			Node[] tails = new Node[cols];
			int[] sizes = new int[cols];
			
			for(int i = 0; i < cols; ++i) {
				matrix[i] = new Node(-1, -1, 0, null);
				tails[i] = matrix[i];
			}
			
			for(int currRow = 0; currRow < rows; ++currRow) {
				int numEntries = in.nextInt();
				Queue<Integer> queue = new LinkedList<Integer>();
				for(int currEntry = 0; currEntry < numEntries; ++currEntry) {
					queue.add(in.nextInt()-1);
				}
				for(int currEntry = 0; currEntry < numEntries; ++currEntry) {
					int currCol = queue.poll();
					int currValue = in.nextInt();
					tails[currCol].next = new Node(currRow, currCol, currValue, null);
					tails[currCol] = tails[currCol].next;
					++sizes[currCol];
				}
			}
			
			System.out.println(cols + " " + rows);
			for(int currCol = 0; currCol < cols; ++currCol) {
				System.out.print(sizes[currCol]);
				for(Node currEntry = matrix[currCol].next; currEntry != null; currEntry = currEntry.next) {
					System.out.print(" " + (currEntry.row+1));
				}
				System.out.println();
				
				for(Node currEntry = matrix[currCol].next; currEntry!= null && currEntry.next != null; currEntry = currEntry.next) {
					System.out.print(currEntry.value + " ");
				}
				if(matrix[currCol] != tails[currCol]) {
					System.out.println(tails[currCol].value);
				} else {
					System.out.println();
				}
			}
		}
	}
}

class Node {
	public int row;
	public int col;
	public int value;
	public Node next;
	
	public Node(int r, int c, int v, Node n) {
		row = r;
		col = c;
		value = v;
		next = n;
	}
}