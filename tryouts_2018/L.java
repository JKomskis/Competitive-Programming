import java.util.*;

public class L {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int points = in.nextInt();
		int timeInt = in.nextInt();
		
		int[] x = new int[points];
		int[] y = new int[points];
		int[] time = new int[points];
		for(int i = 0; i < points; ++i) {
			x[i] = in.nextInt();
			y[i] = in.nextInt();
			time[i] = in.nextInt();
		}
		
		double actualDistance = 0;
		for(int i = 0; i < points-1; ++i) {
			actualDistance += distance(x[i], y[i], x[i+1], y[i+1]);
		}
		
		double measuredDistance = 0;
		int startPoint = 0;
		int endPoint = 1;
		int currTime = 0;
		double prevX = x[0];
		double prevY = y[0];
		for(; endPoint < points; ++startPoint, ++endPoint) {
			//System.out.println(currTime);
			while(currTime >= time[startPoint] && currTime <= time[endPoint]) {
				double currX = interpolate(x[startPoint], x[endPoint], time[startPoint], time[endPoint], currTime);
				double currY = interpolate(y[startPoint], y[endPoint], time[startPoint], time[endPoint], currTime);
				
				//System.out.println("Measuring from " + prevX + " " + prevY + " to " + currX + " " + currY);
				measuredDistance += distance(prevX, prevY, currX, currY);
				currTime += timeInt;
				prevX = currX;
				prevY = currY;
			}
		}
		
		if(currTime - timeInt != time[points-1]) {
			measuredDistance += distance(prevX, prevY, x[points-1], y[points-1]);
		}		
		
		//System.out.println(actualDistance);
		//System.out.println(measuredDistance);
		
		System.out.println( (actualDistance - measuredDistance)/actualDistance * 100);
	}
	
	public static double distance(double x1, double y1, double x2, double y2) {
		double dx = Math.abs(x1-x2);
		double dy = Math.abs(y1-y2);
		return Math.sqrt(dx*dx + dy*dy);
	}
	
	public static double interpolate(double x1, double x2, double startTime, double endTime, double currTime) {
		return x1 + ((x2-x1) * (currTime-startTime) / (endTime-startTime));
	}
}