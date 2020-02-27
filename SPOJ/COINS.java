import java.util.*;

public class COINS {
	static HashMap<Integer, Long> optimalValues;
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		optimalValues = new HashMap<>();
		optimalValues.put(0, 0l);
		
		while(in.hasNext()) {
			int coin = in.nextInt();
			
			System.out.println(getOptimalValue(coin));
		}
	}
	
	public static long getOptimalValue(int coin) {
		if(optimalValues.containsKey(coin)) {
			return optimalValues.get(coin);
		}
		
		Long optimalValue = Math.max(coin, getOptimalValue(coin/2) + getOptimalValue(coin/3) + getOptimalValue(coin/4));
		optimalValues.put(coin, optimalValue);
		return optimalValue;
	}
}