import java.util.*;

public class evenupsolitaire {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		Stack<Integer> stack = new Stack<>();
		stack.push(in.nextInt());
		for(int i = 1; i < n; ++i) {
			int newInt = in.nextInt();
			
			if(stack.isEmpty()) stack.push(newInt);
			else if( ((newInt & 1) ^ (stack.peek() & 1)) == 0 ) {
				stack.pop();
			} else {
				stack.push(newInt);
			}
		}
		
		System.out.println(stack.size());
	}
}