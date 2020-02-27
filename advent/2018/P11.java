import java.util.*;

public class P11 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<List<Integer>> coords = new ArrayList<>();
		while(in.hasNext()){
			List<Integer> coord = new ArrayList<>();
			String x = in.next();
			coord.add(Integer.parseInt(x.substring(0, x.length()-1)));
			int y = in.nextInt();
			coord.add(y);
			coords.add(coord);
		}
		//System.out.println(coords);
		
		char[][] map = new char[1000][1000];
		int[][] dist = new int[1000][1000];
		char currLet = 'A';
		HashMap<Character, Integer> num = new HashMap<>();
		Queue<List<Integer>> queue = new LinkedList<>();
		for(List<Integer> coord: coords) {
			map[coord.get(0)][coord.get(1)] = currLet;
			dist[coord.get(0)][coord.get(1)] = 0;
			queue.add(coord);
			num.put(currLet, 1);
			++currLet;
		}
		System.out.println(num);
		
		int[] dx = {-1, 0, 0, 1};
		int[] dy = {0, -1, 1, 0};
		
		int currDist = 1;
		while(!queue.isEmpty()) {
			Queue<List<Integer>> newQueue = new LinkedList<>();
			while(!queue.isEmpty()) {
				
				List<Integer> coord = queue.poll();
				for(int i = 0; i < dx.length; ++i){
					List<Integer> newCoord = new ArrayList<>();
					newCoord.add(coord.get(0)+dx[i]);
					newCoord.add(coord.get(1)+dy[i]);
					
					if(newCoord.get(0) < 0 || newCoord.get(0) >= map.length) continue;
					if(newCoord.get(1) < 0 || newCoord.get(1) >= map.length) continue;
					if(map[newCoord.get(0)][newCoord.get(1)] == '.') continue;
					if(map[coord.get(0)][coord.get(1)] == '.') continue;
					//System.out.println(coord);
					//System.out.println(map[coord.get(0)][coord.get(1)]);
					//System.out.println(newCoord);
					
					if(map[newCoord.get(0)][newCoord.get(1)] == '.') {
						
					} else if(map[newCoord.get(0)][newCoord.get(1)] == '\0') {
						map[newCoord.get(0)][newCoord.get(1)] = map[coord.get(0)][coord.get(1)];
						dist[newCoord.get(0)][newCoord.get(1)] = currDist;
						num.put(map[coord.get(0)][coord.get(1)], num.get(map[coord.get(0)][coord.get(1)]) + 1);
						newQueue.add(newCoord);
					} else if(dist[newCoord.get(0)][newCoord.get(1)] == currDist && map[newCoord.get(0)][newCoord.get(1)] != map[coord.get(0)][coord.get(1)]) {
						//System.out.println(map[newCoord.get(0)][newCoord.get(1)]);
						num.put(map[newCoord.get(0)][newCoord.get(1)], num.get(map[newCoord.get(0)][newCoord.get(1)]) - 1);
						map[newCoord.get(0)][newCoord.get(1)] = '.';
					}
				}
				
			}
		
		queue = newQueue;
		++currDist;
		}
		
		for(int i = 0; i < map.length; ++i) {
			for(int j = 0; j < map.length; ++j) {
				System.out.print(map[i][j] + "/" + dist[i][j] + " ");
			}
			System.out.println();
		}
		
		for(int i = 0; i < map.length; ++i) {
			num.remove(map[0][i]);
			num.remove(map[map.length-1][i]);
			num.remove(map[i][0]);
			num.remove(map[i][map.length-1]);
		}
		
		int max = 0;
		for(Map.Entry<Character, Integer> entry: num.entrySet()) {
			max = Math.max(max, entry.getValue());
		}
		
		System.out.println(max);
		
	}
}