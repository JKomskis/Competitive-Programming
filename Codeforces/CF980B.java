import java.util.*;

public class CF980B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int width = in.nextInt();
		int hotels = in.nextInt();
		
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < width; ++i) sb.append('.');
		String topAndBottomRows = sb.toString();
		
		
		if( (hotels & 1) == 0) {
			System.out.println("YES");
			
			for(int i = 0; i < hotels/2; ++i) sb.setCharAt(i+1, '#');
			String middleRows = sb.toString();
			
			System.out.println(topAndBottomRows);
			System.out.println(middleRows);
			System.out.println(middleRows);
			System.out.println(topAndBottomRows);
			
		} else {
			System.out.println("YES");
			
			if(hotels <= width - 2) {
				for(int i = 0; i < hotels; ++i) sb.setCharAt(i+1, '#');
				String secondRow = sb.toString();
				
				System.out.println(topAndBottomRows);
				System.out.println(secondRow);
				System.out.println(topAndBottomRows);
				System.out.println(topAndBottomRows);
			} else {
				System.out.println(topAndBottomRows);
				
				for(int i = 0; i < width-2; ++i) sb.setCharAt(i+1, '#');
				String secondRow = sb.toString();
				System.out.println(secondRow);
				
				sb.setCharAt(width/2, '.');
				for(int i = 0; i < (width/2-1) - ( hotels - (width - 2) ) / 2; ++i) {
					sb.setCharAt( 1+i, '.' );
					sb.setCharAt( width-2-i, '.' );
				}
				System.out.println(sb.toString());
				System.out.println(topAndBottomRows);
			}
		}
	}
}