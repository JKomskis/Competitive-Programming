import java.util.*;

public class P6 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<List<Integer>> claims = new ArrayList<>();
		int[][] covered = new int[2010][2010];
		while(in.hasNext()) {
			in.next();
			in.next();
			String coords = in.next();
			int fromLeft = Integer.parseInt(coords.substring(0, coords.indexOf(",")));
			int fromTop = Integer.parseInt(coords.substring(coords.indexOf(",")+1, coords.length()-1));
			
			String size = in.next();
			int width = Integer.parseInt(size.substring(0, size.indexOf("x")));
			int height = Integer.parseInt(size.substring(size.indexOf("x")+1));
			System.out.println(width + " " + height);
			List<Integer> claim = new ArrayList<>();
			claim.add(fromLeft);
			claim.add(fromTop);
			claim.add(width);
			claim.add(height);
			claims.add(claim);
			
			for(int i = fromTop; i < fromTop + height; ++i) {
				for(int j = fromLeft; j < fromLeft + width; ++j) {
					covered[i][j] += 1;
				}
			}
		}
		
		for(List<Integer> claim: claims) {
			boolean good = true;
			for(int i = claim.get(1); i < claim.get(1) + claim.get(3); ++i) {
				for(int j = claim.get(0); j < claim.get(0) + claim.get(2); ++j) {
					if(covered[i][j] > 1) {
						good = false;
						break;
					}
				}
				if(!good) break;
			}
			if(good) {
				System.out.println(claim);
			}
		}
	}
}