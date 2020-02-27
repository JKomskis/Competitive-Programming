import java.util.*;

public class P5 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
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
			
			for(int i = fromTop; i < fromTop + height; ++i) {
				for(int j = fromLeft; j < fromLeft + width; ++j) {
					covered[i][j] += 1;
				}
			}
		}
		
		int ans = 0;
		for(int i = 0; i < covered.length; ++i) {
			for(int j = 0; j < covered[0].length; ++j) {
				if(covered[i][j] > 1) {
					++ans;
				}
			}
		}
		System.out.println(ans);
	}
}