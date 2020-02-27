import java.util.*;

public class C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		while(in.hasNext()){
			int n = in.nextInt();
			int numQueries = in.nextInt();
			
			HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
			for(int i = 1; i <= n; ++i) {
				int currNum = in.nextInt();
				ArrayList<Integer> list = map.get(currNum);
				if(list == null) {
					list = new ArrayList<>();
					map.put(currNum, list);
				}
				list.add(i);
			}
			
			for(int q = 0; q < numQueries; ++q) {
				int occurance = in.nextInt();
				int num = in.nextInt();
				ArrayList<Integer> list = map.get(num);
				if(list == null || list.size() < occurance) {
					System.out.println(0);
				} else {
					System.out.println(list.get(occurance-1));
				}
			}
		}
	}
}