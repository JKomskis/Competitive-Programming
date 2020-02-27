import java.util.*;

public class F {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		int n = in.nextInt();
		char[] flats = in.next().toCharArray();
		Set<Character> types = new HashSet<>();
		
		for(int f = 0; f < flats.length; ++f){
			types.add(flats[f]);
		}
		int numTypes = types.size();
		
		int min = n;
		int leftFlat = 0;
		int rightFlat = 0;
		HashMap<Character, Integer> inv = new HashMap<>();
		inv.put(flats[0], 1);
		
		while(rightFlat < flats.length) {
			boolean done = false;
			//growth phase
			while(inv.size() < numTypes) {
				++rightFlat;
				if(rightFlat >= flats.length) {
					done = true;
					break;
				}
				if(inv.containsKey(flats[rightFlat])) {
					inv.put(flats[rightFlat], inv.get(flats[rightFlat]) + 1);
				} else {
					inv.put(flats[rightFlat], 1);
				}
			}
			if(done) break;
			
			min = Math.min(min, rightFlat-leftFlat+1);
			
			//shrink phase
			if(inv.get(flats[leftFlat]) == 1) {
				inv.remove(flats[leftFlat]);
			} else {
				inv.put(flats[leftFlat], inv.get(flats[leftFlat])-1);
			}
			++leftFlat;
			//min = Math.min(min, rightFlat-leftFlat+1);
		}
		
		System.out.println(min);
	}
	
}