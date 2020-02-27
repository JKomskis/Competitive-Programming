import java.util.*;

public class UVa12582 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		for(int currCase = 1; currCase <= cases; ++currCase) {
			String traversal = in.next();
			Stack<Character> stack = new Stack<Character>();
			stack.push(traversal.charAt(0));
			int currChar = 1;
			
			int[] paths = new int[26];
			
			while(currChar != traversal.length()-1) {
				
				++paths[stack.peek()-'A'];
					
				if(traversal.charAt(currChar) == stack.peek()) {
					stack.pop();
				} else {
					stack.push(traversal.charAt(currChar));
				}
				
				++currChar;
			}
			
			System.out.println("Case " + currCase);
			for(int i = 0; i < 26; ++i) {
				if(paths[i] > 0) {
					System.out.println( (char)('A' + i) + " = " + paths[i] );
				}
			}
		}
	}
}