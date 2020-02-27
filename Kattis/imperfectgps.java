import java.util.*;

public class imperfectgps {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		long numDataPoints = in.nextInt();
		long pollTime = in.nextInt();
		
		Point oldRealPoint = new Point(in.nextInt(), in.nextInt());
		long oldRealTime = in.nextInt();
		Point newRealPoint = new Point(in.nextInt(), in.nextInt());
		long newRealTime = in.nextInt();
		double totalRealDistance = 0;
		
		Point oldGpsPoint = oldRealPoint;
		long oldGpsTime = oldRealTime;
		Point newGpsPoint = null;
		long newGpsTime = oldRealTime + pollTime;
		double totalGpsDistance = 0;
		
		while(in.hasNext() || oldRealPoint != newRealPoint) {
			while(!(newGpsTime >= oldRealTime && newGpsTime <= newRealTime)) {
				//System.out.print("Real distance ");
				totalRealDistance += oldRealPoint.distance(newRealPoint);
				
				oldRealPoint = newRealPoint;
				oldRealTime = newRealTime;
				
				if(!in.hasNext()) {
					break;
				} else {
					newRealPoint = new Point(in.nextInt(), in.nextInt());
					newRealTime = in.nextInt();
				}
				
			}
			
			newGpsPoint = linearInterpolation(oldRealPoint, oldRealTime, newRealPoint, newRealTime, newGpsTime);
			
			//System.out.print("GPS distance ");
			totalGpsDistance += oldGpsPoint.distance(newGpsPoint);
			oldGpsPoint = newGpsPoint;
			oldGpsTime = newGpsTime;
			
			newGpsTime += pollTime;
		}
		
		//System.out.println(totalRealDistance);
		//System.out.println(totalGpsDistance);
		
		System.out.println( (totalRealDistance - totalGpsDistance) / totalRealDistance * 100 );
	}
	
	public static Point linearInterpolation(Point source, long sourceTime, Point destination, long destinationTime, long currTime) {
		long timeDiff = destinationTime - sourceTime;
		
		if(timeDiff == 0) {
			return new Point(source.x, source.y);
		}
		
		double dx = (double)(destination.x - source.x) / timeDiff;
		double dy = (double)(destination.y - source.y) / timeDiff;
		
		return new Point(source.x + (dx * (currTime - sourceTime)), source.y + (dy * (currTime - sourceTime) ));
	}
}

class Point {
	public double x,y;
	
	public Point(double a, double b) {
		x = a;
		y = b;
	}
	
	public double distance(Point other) {
		//System.out.println("Calculating distance from (" + x + ", " + y + ") to (" + other.x + ", " + other.y + ")");		
		double dx = (double)(x) - (double)(other.x);
		double dy = (double)(y) - (double)(other.y);
		return Math.sqrt( dx * dx + dy * dy );
	}
}
