import java.util.*;

public class TreasureMap{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int mineCount = in.nextInt();
		int pathCount = in.nextInt();
		
		int[] gold = new int[mineCount];
		int[] diminishingRates = new int[mineCount];
		
		int maxTime = 0;
		
		for(int i = 0; i < mineCount; ++i){
			gold[i] = in.nextInt();
			diminishingRates[i] = in.nextInt();
			maxTime = Math.max(maxTime, (gold[i]/diminishingRates[i]) + 1);
		}
		
		HashMap<Integer, ArrayList<Path>> paths = new HashMap<Integer, ArrayList<Path>>();
		
		for(int i = 0; i < pathCount; ++i){
			int source = in.nextInt()-1;
			int dest = in.nextInt()-1;
			int travelTime = in.nextInt();
			
			Path p1 = new Path(dest, travelTime);
			Path p2 = new Path(source, travelTime);
			
			if(!paths.containsKey(source)){
				paths.put(source, new ArrayList<Path>());
			}
			if(!paths.containsKey(dest)){
				paths.put(dest, new ArrayList<Path>());
			}
			
			ArrayList<Path> temp = paths.get(source);
			temp.add(p1);
			paths.put(source, temp);
			
			ArrayList<Path> temp2 = paths.get(dest);
			temp2.add(p2);
			paths.put(dest, temp2);
			
			
		}
		int[][] dp = new int[mineCount][maxTime];
		
		int answer = gold[0];
		dp[0][0] = gold[0];
		
		for(int i = 0; i < maxTime; ++i){
			for(int j = 0; j < mineCount; ++j){
				if(dp[j][i] == 0){
					//no possible way of getting there
					continue;
				} else {
					ArrayList<Path> destinations = paths.get(j);
					if(destinations == null){
						continue;
					}
					for(Path path : destinations){
						//get the gold at the destination
						//update dp[destination][currentTime + travelTime]
						int travelTo = path.destination;
						int time = path.travelTime;
						int newTime = i + time;
						
						//check if new time is < maxTime
						if(newTime < maxTime){
							int goldOnceWeGetThere = Math.max(0, gold[travelTo] - (diminishingRates[travelTo]*newTime));
							int currentGold = dp[j][i];
							dp[travelTo][newTime] = Math.max(dp[travelTo][newTime], goldOnceWeGetThere + currentGold);
							answer = Math.max(answer, dp[travelTo][newTime]);
						}
						
					}
				}
			}
		}
		for(int i = 0; i < maxTime; ++i){
			for(int j = 0; j < mineCount; ++j){
				System.out.print(dp[j][i] + " ");
			}
			System.out.println();
		}
		
		System.out.println(answer);
	}

}

class Path{
	public int destination;
	public int travelTime;
	Path(int a, int b){
		destination = a;
		travelTime = b;
	}
}