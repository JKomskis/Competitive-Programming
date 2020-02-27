import java.util.*;

public class P8 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<String> events = new ArrayList<>();
		while(in.hasNext()) {
			events.add(in.nextLine());
		}
		Collections.sort(events);
		
		HashMap<Integer, List<Integer>> totalAsleep = new HashMap<>();
		int[] freqAsleep = new int[61];
		int guard = Integer.parseInt(
			events.get(0).substring(
				events.get(0).indexOf("Guard #") + 7,
				events.get(0).indexOf(" begins")
			));
		int sleepStart = 0;
		for(int i = 1; i < events.size(); ++i) {
			if(events.get(i).indexOf("Guard #") != -1) {
				guard = Integer.parseInt(
					events.get(i).substring(
						events.get(i).indexOf("Guard #")+7,
						events.get(i).indexOf(" begins")
				));
			} else {
				if(events.get(i).indexOf("falls asleep") != -1) {
					sleepStart = Integer.parseInt(events.get(i).substring(
						events.get(i).indexOf("00:") + 3, events.get(i).indexOf("]")));
				} else {
					int sleepEnd = Integer.parseInt(events.get(i).substring(events.get(i).indexOf("00:") + 3, events.get(i).indexOf("]")));
					if(!totalAsleep.containsKey(guard)) {
						List<Integer> list = new ArrayList<>();
						totalAsleep.put(guard, list);
						for(int j = 0; j < 61; ++j) {
							list.add(0);
						}
					}
					
					List<Integer> list = totalAsleep.get(guard);
						for(int j = sleepStart; j < sleepEnd; ++j) {
							list.set(j, list.get(j)+1);
						}
					}
				}
			}
		
		int guardMax = 0;
		int max = Integer.MIN_VALUE;
		int minuteMax = 0;
		for(Map.Entry<Integer, List<Integer>> entry: totalAsleep.entrySet()) {
			for(int i = 0; i < entry.getValue().size(); ++i) {
				if(entry.getValue().get(i) > max) {
					max = entry.getValue().get(i);
					guardMax = entry.getKey();
					minuteMax = i;
				}
			}
		}
		
		System.out.println(guardMax);
		System.out.println(minuteMax);
	}
}

class Event {
	
}