import java.util.*;

public class CF822C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numVouchers = in.nextInt();
		int days = in.nextInt();
		HashMap<Integer, ArrayList<Voucher>> durationMap = new HashMap<>();
		
		for(int i = 0; i < numVouchers; ++i) {
			Voucher v = new Voucher(in.nextInt(), in.nextInt(), in.nextInt());
			ArrayList<Voucher> list = durationMap.getOrDefault(v.duration(), new ArrayList<Voucher>());
			list.add(v);
			durationMap.put(v.duration(), list);
		}
		for(ArrayList<Voucher> list: durationMap.values()) {
			Collections.sort(list);
		}
		
		int minCost = Integer.MAX_VALUE;
		for(Map.Entry<Integer, ArrayList<Voucher>> entry: durationMap.entrySet()) {
			//System.out.println(entry.getKey());
			for(Voucher v: entry.getValue()) {
				//System.out.println("    " + v.startDay + "->" + v.endDay + " " + v.price);
				ArrayList<Voucher> possible = durationMap.getOrDefault(days - v.duration(), new ArrayList<>());
				System.out.println("left: " + (days - v.duration()));
				int min = 0;
				int max = possible.size() - 1;
				int middle = min + (max-min)/2;
				while(min < max && possible.get(middle).startDay < v.endDay + 1) {
					if(possible.get(middle).startDay < v.endDay + 1) {
						min = middle + 1;
					} else {
						max = middle - 1;
					}
					middle = min + (max-min)/2;
					//System.out.println(middle);
				}
				System.out.println("middle: " + middle);
				int minPrice = possible.get(middle).price;
				for(int i = middle; i < possible.size(); ++i) {
					minPrice = Math.min(minPrice, possible.get(middle).price);
				}
				minCost = Math.min(minCost, v.price + min);
			}
		}
		
		System.out.println(minCost);
	}
}

class Voucher implements Comparable<Voucher>{
	int startDay, endDay, price;
	
	public Voucher(int startDay, int endDay, int price) {
		this.startDay = startDay;
		this.endDay = endDay;
		this.price = price;
	}
	
	public int duration() {
		return endDay - startDay + 1;
	}
	
	@Override
	public int compareTo(Voucher other) {
		if(startDay < other.startDay) {
			return -1;
		} else if(startDay > other.startDay) {
			return 1;
		} else {
			if(price < other.price) {
				return -1;
			} else {
				return 1;
			}
		}
	}
}