import java.util.*;

public class UVa11512 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		
		while(cases --> 0) {
		
			String input = in.next();
			String[] suffixes = new String[input.length()];
			for(int i = 0; i < input.length(); ++i) {
				suffixes[i] = input.substring(i);
			}
			
			Arrays.sort(suffixes);
			
			HashMap<String, Integer> freq = new HashMap<>();
			for(int i = 1; i < input.length(); ++i) {
				int pos = 0;
				//System.out.println(suffixes[i] + " " + suffixes[i-1]);
				while(pos < suffixes[i].length() && pos < suffixes[i-1].length() && suffixes[i].charAt(pos) == suffixes[i-1].charAt(pos)) ++pos;
				if(pos != 0) {
					String prefix = suffixes[i].substring(0, pos);
					freq.put(prefix, freq.getOrDefault(prefix, 1)+1);
				}
				//System.out.println(pos);
			}
			
			if(freq.isEmpty()) {
				System.out.println("No repetitions found!");
				continue;
			}
			
			int max = Integer.MIN_VALUE;
			String lcp = "";
			for(Map.Entry<String, Integer> entry: freq.entrySet()) {
				if(entry.getKey().length() > lcp.length() || (entry.getKey().length() == lcp.length() && entry.getKey().compareTo(lcp) < 0)) {
					max = entry.getValue();
					lcp = entry.getKey();
				}
			}
			
			System.out.println(lcp + " " + max);
		}		
	}
}