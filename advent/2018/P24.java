import java.util.*;

public class P24 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		in.next();in.next();
		
		StringBuilder state = new StringBuilder(in.next());
		
		Map<String, Character> trans = new HashMap<>();
		while(in.hasNext()) {
			String cond = in.next();
			in.next();
			Character result = in.next().charAt(0);
			trans.put(cond, result);
		}
		
		int firstIdx = 0;
		
		for(int g = 1; g <= 1000; ++g) {
			if(state.charAt(0) == '#') {
				state.insert(0, "....");
				firstIdx -= 4;
			} else if(state.charAt(1) == '#') {
				state.insert(0, "...");
				firstIdx -= 3;
			} else if(state.charAt(2) == '#') {
				state.insert(0, "..");
				firstIdx -= 2;
			} else if(state.charAt(3) == '#') {
				state.insert(0, ".");
				firstIdx -= 1;
			}
			
			if(state.charAt(state.length()-1) == '#') {
				state.append("....");
			} else if(state.charAt(state.length()-2) == '#') {
				state.append("...");
			} else if(state.charAt(state.length()-3) == '#') {
				state.append("..");
			} else if(state.charAt(state.length()-4) == '#') {
				state.append(".");
			}
			
			//System.out.println("state after expand " + state);
			
			StringBuilder newState = new StringBuilder(state);
			for(int i = 0; i < state.length()-5; ++i) {
				//System.out.println(i + " " + state.substring(i, i+5) + " " + trans.getOrDefault(state.substring(i, i+5), '.'));
				newState.setCharAt(i+2, trans.get(state.substring(i, i+5)));
			}
			
			state = newState;
		}
		
		System.out.println(state.toString());
		
		int sum = 0;
		for(int i = 0; i < state.length(); ++i) {
			if(state.charAt(i) == '#') {
				sum += firstIdx + i;
				System.out.println(firstIdx + i);
			}
		}
		
		System.out.println(state.toString());
		System.out.println(sum);
	}

}