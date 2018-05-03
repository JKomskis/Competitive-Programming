//https://uva.onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=631&page=show_problem&problem=1167
import java.util.*;

public class UVa10226 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		//clear empty line
		in.nextLine();
		in.nextLine();
		
		while(cases --> 0) {
			TreeMap<String, Integer> treeCounts = new TreeMap<>();
			double total = 0;
			
			String input = "";
			input = in.nextLine();
			
			while(!input.equals("")) {
				int oldCount = treeCounts.getOrDefault(input, 0);
				treeCounts.put(input, oldCount+1);
				
				++total;
				
				//check for end of last test case
				if(!in.hasNextLine()) break;
				input = in.nextLine();
			}
			
			for(Map.Entry<String, Integer> entry: treeCounts.entrySet()) {
				System.out.print(entry.getKey() + " ");
				System.out.printf("%.4f\n", treeCounts.get(entry.getKey())/total * 100);
			}
			
			if(cases != 0) {
				System.out.println();
			}
		}
	}
}
