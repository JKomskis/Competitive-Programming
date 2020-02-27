import java.util.*;

public class UVa920 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			int numPoints = in.nextInt();
			if(numPoints == 0) {
				System.out.println(0);
				continue;
			}
			
			ArrayList<Point> points = new ArrayList<>(numPoints);
			
			for(int i = 0; i < numPoints; ++i) {
				points.add(new Point(in.nextInt(), in.nextInt()));
			}
			
			Collections.sort(points, new PointXComparator());
			
			/*for(Point p: points) {
				System.out.println("(" + p.x + " " + p.y + ")");
			}*/
			
			double totalLength = 0;
			Point lastPoint = points.get(0);
			int currPoint = 1;
			while(currPoint < numPoints) {
				if(lastPoint.y > points.get(currPoint).y) {
					++currPoint;
					continue;
				}
				
				double dx = points.get(currPoint-1).x - points.get(currPoint).x;
				double factor = (lastPoint.y-points.get(currPoint-1).y) / (points.get(currPoint).y-points.get(currPoint-1).y);
				Point sunStartPoint = new Point(points.get(currPoint-1).x - (dx*factor), lastPoint.y);
				
				//System.out.println("start: (" + sunStartPoint.x + " " + sunStartPoint.y + ") end: (" + points.get(currPoint).x + " " + points.get(currPoint).y + ")");
				totalLength += sunStartPoint.distance(points.get(currPoint));
				
				lastPoint = points.get(currPoint);
				++currPoint;
			}
			
			System.out.printf("%.2f\n", totalLength);
		}
	}
}

class Point {
	public double x, y;
	
	public Point(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	public double distance(Point other) {
		double dx = (x) - (other.x);
		double dy = (y) - (other.y);
		
		return Math.sqrt(dx*dx + dy*dy);
	}
}

class PointXComparator implements Comparator<Point> {
	@Override
	public int compare(Point a, Point b) {
		if(a.x < b.x) {
			return 1;
		} else {
			return -1;
		}
	}
}