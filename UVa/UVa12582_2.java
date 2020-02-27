import java.util.*;

public class UVa12582_2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		for(int c = 1; c <= cases; ++c) {
			String input = in.next();
			
			TreeMap<Character, Integer> trails = new TreeMap<>();
			Stack<Character> stack = new Stack<>();
			stack.push(input.charAt(0));
			for(int i = 1; i < input.length(); ++i) {
				if(input.charAt(i) != stack.peek()) {
					trails.put(stack.peek(), trails.getOrDefault(stack.peek(), 0)+1);
					stack.push(input.charAt(i));
					trails.put(stack.peek(), trails.getOrDefault(stack.peek(), 0)+1);
				} else {
					stack.pop();
				}
			}
			
			System.out.println("Case " + c);
			for(Map.Entry<Character, Integer> entry: trails.entrySet()) {
				System.out.println(entry.getKey() + " = " + entry.getValue());
			}
		}
	}
}