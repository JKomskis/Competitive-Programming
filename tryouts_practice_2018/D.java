import java.util.*;

public class D {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int cases = in.nextInt();
		in.nextLine();in.nextLine();
		while(cases-- > 0) {
			HashMap<String, Integer> map = new HashMap<>();
			ArrayList<String> alphaOrder = new ArrayList<String>();
			
			String species;
			double total = 0;
			while(in.hasNext() && !(species = in.nextLine()).equals("")) {
				Integer num = map.get(species);
				if(num == null) {
					map.put(species, 1);
					alphaOrder.add(species);
				} else {
					map.put(species, num+1);
				}
				++total;
			}
			
			Collections.sort(alphaOrder);
			for(String s: alphaOrder) {
				System.out.printf("%s %.4f\n", s, map.get(s)/total*100);
			}
			if(cases != 0) System.out.println();
		}
	}
}