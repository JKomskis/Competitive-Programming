import java.util.*;

public class convexpolygonarea {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			int numPoints = in.nextInt();
			
			int[] x = new int[numPoints];
			int[] y = new int[numPoints];
			
			for(int i = 0; i < numPoints; ++i) {
				x[i] = in.nextInt();
				y[i] = in.nextInt();
			}
			
			double area = 0;
			for(int i = 0; i < numPoints; ++i) {
				area += x[i] * y[ (i+1)%numPoints ];
				area -= x[ (i+1)%numPoints ] * y[i];
			}
			
			System.out.println(0.5 * Math.abs(area));
		}
	}
}