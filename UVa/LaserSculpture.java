import java.util.Scanner;

public class LaserSculpture {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int height = in.nextInt();
		if(height == 0) return;
		
		int length = in.nextInt();
		
		while(true) {
			
			int total = 0;
			
			int lastWidth = 0;
			int curWidth = in.nextInt();
			
			for(int i = 1; i < length; ++i) {
				lastWidth = curWidth;
				curWidth = in.nextInt();
				
				if(curWidth - lastWidth > 0) {
					total += curWidth - lastWidth;
				}
			}

			if(height - curWidth > 0) {
					total += height - curWidth;
			}
			
			System.out.println(total);
			
			height = in.nextInt();
			if(height == 0) return;
			
			length = in.nextInt();
		}
	}
}