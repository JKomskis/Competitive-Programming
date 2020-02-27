import java.util.*;

public class CF1113A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cities = in.nextInt();
		int cap = in.nextInt();
		
		int currCity = 1;
		int currFuel = 0;
		int totalCost = 0;
		while(currCity != cities) {
			int gasToGet = Math.min(cap-currFuel, cities-currCity-currFuel);
			currFuel += gasToGet;
			totalCost += gasToGet * currCity;
			++currCity;
			--currFuel;
		}
		
		System.out.println(totalCost);
	}
}