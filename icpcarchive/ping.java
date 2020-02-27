import java.util.*;

public class ping {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		while(in.hasNext()) {
			String input = in.next();
			if(input.equals("0")) break;
			
			boolean evenNum = input.charAt(0) == '0' ? true : false;
			
			boolean[] expected = new boolean[input.length()];
			ArrayList<Integer> present = new ArrayList<>();
			for(int i = 1; i < input.length(); ++i) {
				boolean ping = input.charAt(i) == '1' ? true : false;
				if(ping != expected[i]) {
					present.add(i);
					for(int j = i+i; j < input.length(); j += i) {
						expected[j] = !expected[j];
					}
				}
			}
			
			for(int i = 0; i < present.size()-1; ++i) {
				System.out.print(present.get(i) + " ");
			}
			System.out.println(present.get(present.size()-1));
		}
	}
}