import java.util.*;

public class P13 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		List<Set<Character>> prereqs = new ArrayList<>();
		for(int i = 0; i < 26; ++i) {
			prereqs.add(new HashSet<>());
		}

		while(in.hasNext()){
			String line = in.nextLine();
			//System.out.println(line);
			char prereq = line.charAt(5);
			char step = line.charAt(36);
			prereqs.get(step-'A').add(prereq);
		}
		System.out.println(prereqs);
		
		List<Character> order = new ArrayList<>();
		while(order.size() < 26) {
			System.out.println(order);
			System.out.println(prereqs);
			for(int i = 0; i < prereqs.size(); ++i){
				if(prereqs.get(i).isEmpty() && !order.contains((char)('A'+i))) {
					order.add((char)('A'+i));
					for(int j = 0; j < prereqs.size(); ++j){
						prereqs.get(j).remove((char)('A'+i));
					}
					break;
				}
			}			
		}
		
		for(Character c: order) {
			System.out.print(c);
		}
		System.out.println();
	}
}