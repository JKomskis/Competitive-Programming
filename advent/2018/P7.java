import java.util.*;

public class P7 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<String> events = new ArrayList<>();
		while(in.hasNext()) {
			events.add(in.nextLine());
		}
		Collections.sort(events);
		
		HashMap<Integer, Integer> totalAsleep = new HashMap<>();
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
					totalAsleep.put(guard, totalAsleep.getOrDefault(guard, 0) + sleepEnd - sleepStart);
					
					if(guard == 2633) {
						for(int j = sleepStart; j < sleepEnd; ++j) {
							++freqAsleep[j];
						}
					}
				}
			}
		}
		
		int guardMax = 0;
		int max = Integer.MIN_VALUE;
		for(Map.Entry<Integer, Integer> entry: totalAsleep.entrySet()) {
			if(entry.getValue() > max) {
				max = entry.getValue();
				guardMax = entry.getKey();
			}
		}
		
		System.out.println(guardMax);
		
		for(int i = 0; i < freqAsleep.length; ++i) {
			System.out.print(i + " " + freqAsleep[i] + "   ");
		}
	}
}

class Event {
	
}