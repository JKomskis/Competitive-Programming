import java.util.*;

public class CF787B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int universes = in.nextInt();
		int numGroups = in.nextInt();
		
		for(int i = 0; i < numGroups; ++i) {
			int numPeopleInGroup = in.nextInt();
			HashSet<Integer> present = new HashSet<>(numPeopleInGroup);
			boolean safe = false;
			
			for(int j = 0; j < numPeopleInGroup; ++j) {
				int person = in.nextInt();
				
				present.add(person);
				if(present.contains(-person)) {
					safe = true;
					if(in.hasNext()) in.nextLine();
					break;
				}
			}
			
			if(!safe) {
				System.out.println("YES");
				return;
			}
		}
		
		System.out.println("NO");
	}
}