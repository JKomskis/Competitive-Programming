import java.util.*;

public class P14 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		List<Set<Character>> prereqs = new ArrayList<>();
		for(int i = 0; i < 26; ++i) {
			prereqs.add(new HashSet<>());
		}

		while(in.hasNext()){
			String line = in.nextLine();
			//System.out.println(line);
			char prereq = line.charAt(5);
			char step = line.charAt(36);
			prereqs.get(step-'A').add(prereq);
		}
		System.out.println(prereqs);
		
		Integer[] workers = new Integer[5];
		char[] step = new char[5];
		Set<Character> inProgress = new HashSet<>();
		int totalTime = 0;
		List<Character> order = new ArrayList<>();
		while(order.size() < 26) {
			System.out.println(order);
			System.out.println(prereqs);
			for(int w = 0; w < 5; ++w) {
				System.out.print(workers[w] + " ");
			}
			System.out.println();
			for(int w = 0; w < 5; ++w) {
				System.out.print(step[w] + " ");
			}
			System.out.println();
			System.out.println("time: " + totalTime);
			for(int i = 0; i < prereqs.size(); ++i){
				if(prereqs.get(i).isEmpty() && !order.contains((char)('A'+i)) && !inProgress.contains((char)('A'+i))) {
					boolean foundWorker = false;
					for(int w = 0; w < 5; ++w) {
						if(workers[w] == null) {
							workers[w] = getTime((char)('A'+i));
							step[w] = (char)('A'+i);
							foundWorker = true;
							inProgress.add((char)('A'+i));
							break;
						}
					}
				}
				
				
			}
			for(int w = 0; w < 5; ++w) {
				if(workers[w] != null) {
					workers[w] -= 1;
					
					if(workers[w] <= 0) {
						order.add(step[w]);
						for(int j = 0; j < prereqs.size(); ++j){
							prereqs.get(j).remove(step[w]);
						}
						
						workers[w] = null;
						step[w] = '\0';
					}
				}
			}	
			++totalTime;			
		}
		
		for(Character c: order) {
			System.out.print(c);
		}
		System.out.println();
		System.out.println(totalTime);
	}
	
	public static int getTime(char c) {
		return 60 + c-'A' + 1;
	}
}