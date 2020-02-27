import java.util.*;

public class P12 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<List<Integer>> coords = new ArrayList<>();
		while(in.hasNext()){
			List<Integer> coord = new ArrayList<>();
			String x = in.next();
			coord.add(Integer.parseInt(x.substring(0, x.length()-1)));
			int y = in.nextInt();
			coord.add(y);
			coords.add(coord);
		}
		//System.out.println(coords);
		int region = 0;
		for(int i = 0; i < 20001; ++i) {
			for(int j = 0; j < 20001; ++j) {
				int totalDist = 0;
				
				for(List<Integer> coord: coords) {
					totalDist += Math.abs(coord.get(1)-i) + Math.abs(coord.get(0)-j);
				}
				
				if(totalDist < 10000) {
					++region;
					//System.out.print("# ");
				} else {
					//System.out.print(". ");
				}
			}
			//System.out.println();
		}
		
		System.out.println(region);
		
	}
}