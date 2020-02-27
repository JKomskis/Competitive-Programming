import java.util.*;
import java.awt.Point;

public class greetingcard2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int numPoints = in.nextInt();
		HashSet<Point> points = new HashSet<>();
		for(int i = 0; i < numPoints; ++i) {
			points.add(new Point(in.nextInt(), in.nextInt()));
		}
		
		HashSet<Point> offsets = precompute();
		//System.out.println(offsets);
		
		int pairs = 0;
		Point offsetPoint = new Point(0, 0);
		for(Point p: points) {
			for(Point offset: offsets) {
				offsetPoint.x = p.x + offset.x;
				offsetPoint.y = p.y + offset.y;
				if(points.contains(offsetPoint)) {
					++pairs;
				}
			}
		}
		
		System.out.println(pairs/2);
	}
	
	public static HashSet<Point> precompute() {
		HashSet<Point> offsets = new HashSet<>();
		int squared = 2018*2018;
		for(int x = 0; x <= 2018; ++x) {
			for(int y = 0; y <= 2018; ++y) {
				int xySquared = x*x + y*y;
				if(xySquared > squared) {
					break;
				} else if(x*x + y*y == squared) {
					offsets.add(new Point(x, y));
					offsets.add(new Point(-x, y));
					offsets.add(new Point(x, -y));
					offsets.add(new Point(-x, -y));
				}
			}
		}
		return offsets;
	}
}