import java.util.*;

public class companypicnic {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		String ceo = "";
		Map<String, List<String>> children = new HashMap<>();
		Map<String, Double> speed = new HashMap<>();
		
		for(int i = 0; i < n; ++i) {
			String person = in.next();
			double speed = in.nextDouble();
			String manager = in.next();
			
			if(!children.containsKey(person)) {
				children.put(person, new ArrayList<>());
			}
			if(manager.equals("CEO")) {
				ceo = person;
			} else {
				if(!children.containsKey(manager)) {
					children.put(manager, new ArrayList<>());
				}
				children.get(manager).put(person);
			}
			
			speed.put(manager, speed);
		}
		
		solve(ceo);
	}
	
	public static void solve(String person) {
	
	}
}