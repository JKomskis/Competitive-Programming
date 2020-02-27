import java.util.*;

public class E {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		int cases = in.nextInt();
		while(cases-- > 0) {		
			HashMap<Integer, Integer> map = new HashMap<>();
			ArrayList<Integer> lengths = new ArrayList<>();
			
			int numSticks = in.nextInt();
			for(int s = 0; s < numSticks; ++s) {
				int currLength = in.nextInt();
				if(!map.containsKey(currLength)) {
					map.put(currLength, 1);
					lengths.add(currLength);
				} else {
					map.put(currLength, map.get(currLength)+1);
				}
			}
			
			Collections.sort(lengths);
			double min = Integer.MAX_VALUE;
			int len1 = 0;
			int len2 = 0;
			for(int i = 0; i < lengths.size(); ++i) {
				int l1 = Integer.MAX_VALUE;
				int l2 = Integer.MAX_VALUE;
				double score = Integer.MAX_VALUE;
				
				if(map.get(lengths.get(i)) < 2) continue;
				if(map.get(lengths.get(i)) >= 4) {
					l1 = lengths.get(i);
					l2 = lengths.get(i);
				} else {
					l1 = lengths.get(i);
					++i;
					while(i < lengths.size() && map.get(lengths.get(i)) < 2) {
						++i;
					}
					if(i != lengths.size()) {
						l2 = lengths.get(i);
					}
				}
				
				score = Math.pow(2*l1 + 2*l2, 2) / (l1*l2);
				if(score < min) {
					min = score;
					len1 = l1;
					len2 = l2;
				}
			}
			
			/*for(int i = 0; len1 == 0 || len2 == 0; ++i) {
				//System.out.println(len1 + " " + len2);
				//System.out.println(lengths.get(i) + " " + map.get(lengths.get(i)));
				if(map.get(lengths.get(i)) >= 4) {
					if(len1 == 0) {
						len1 = lengths.get(i);
					}
					if(len2 == 0) {
						len2 = lengths.get(i);
					}
				} else if (map.get(lengths.get(i)) >= 2) {
					if(len1 == 0) {
						len1 = lengths.get(i);
					}
					else if(len2 == 0) {
						len2 = lengths.get(i);
					}
				}
			}*/
			
			System.out.println(len1 + " " + len1 + " " + len2 + " " + len2);
		}
		
		
		
		/*
		5 5
		p = 20
		p^2 = 400
		A = 25
		400/25 = 8
		
		5 4
		p = 18
		p^2 = 324
		A = 20
		16.2
		
		*/
		
	}

}
