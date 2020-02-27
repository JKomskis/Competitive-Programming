import java.lang.*;
import java.util.*;
import java.awt.Point;

public class greetingcard {
	public static void main(String[] args) {
		Set<Point> offsets = precompute(2018);
		Scanner in = new Scanner(System.in);
		
		int numPoints = in.nextInt();
		
		HashSet<Point> points = new HashSet<Point>(numPoints);
		
		int pairs = 0;
		
		for(int i = 0; i < numPoints; ++i) {
			points.add(new Point(in.nextInt(), in.nextInt()));
		}
		
		for(Point point: points) {
			for(Point offset: offsets) {
				Point newPoint = new Point(point.x + offset.x, point.y + offset.y);
				if(points.contains(newPoint)) {
					++pairs;
				}
			}
		}
		
		System.out.println(pairs/2);
	}
	
	public static Set<Point> precompute(int distance) {
		Set<Point> offsets = new HashSet<>();
		
		for(double i = 0; i <= distance; ++i) {
			double x = (distance*distance) - (i*i);
			double sqrt = Math.sqrt(x);
			
			if(sqrt == (int)(sqrt)) {
				offsets.add(new Point((int)i, (int)sqrt));
				offsets.add(new Point((int)-i, (int)sqrt));
				offsets.add(new Point((int)i, (int)-sqrt));
				offsets.add(new Point((int)-i, (int)-sqrt));
				
			}
			
		}
		
		return offsets;
	}
}

/*class Point {
	long x, y;
	
	public Point(long x, long y) {
		this.x = x;
		this.y = y;
	}
}*/