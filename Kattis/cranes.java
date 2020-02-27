import java.util.*;

public class cranes {
	static int numCranes;
	static ArrayList<Crane> cranes;
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			numCranes = in.nextInt();
			cranes = new ArrayList<>();
			
			for(int c = 0; c < numCranes; ++c) {
				cranes.add(new Crane(in.nextInt(), in.nextInt(), in.nextInt()));
			}
			
			long totalArea = doPlace(0, 0, 0);
			
			System.out.println(totalArea);
		}
	}
	
	static long doPlace(int currCrane, int placed, int partialArea) {
		//System.out.println(currCrane + " " + placed + " " + partialArea);
		if(currCrane == numCranes) return 0;
		
		long areaIfPlaced = 0;
		boolean canBePlaced = true;
		for(int i = 0; i < currCrane; ++i) {
			if( (placed & (1 << i)) != 0 && cranes.get(currCrane).overlaps(cranes.get(i))) {
				canBePlaced = false;
			}
		}
		if(canBePlaced) {
			//System.out.println("can be placed");
			areaIfPlaced = doPlace(currCrane+1, placed | (1 << currCrane), partialArea) + cranes.get(currCrane).area();
		}
		
		long areaIfNotPlaced = doPlace(currCrane+1, placed, partialArea);
		
		//System.out.println(currCrane + " " + placed + " " + partialArea + " " + areaIfPlaced + " " + areaIfNotPlaced);
		return Math.max(areaIfPlaced, areaIfNotPlaced);
	}
}

class Crane {
	public int x, y, armLength;
	
	public Crane(int x, int y, int armLength) {
		this.x = x;
		this.y = y;
		this.armLength = armLength;
	}
	
	public boolean overlaps(Crane other) {
		double distance = distance(other);
		
		return distance <= (armLength + other.armLength);
	}
	
	public double distance(Crane other) {
		double dx = (double)(x) - (double)(other.x);
		double dy = (double)(y) - (double)(other.y);
		return Math.sqrt(dx * dx + dy * dy);
	}
	
	public long area() {
		return armLength*armLength;
	}
}





	/*public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			int numCranes = in.nextInt();
			ArrayList<Crane> cranes = new ArrayList<>();
			ArrayList<HashSet<Integer>> overlapping = new ArrayList<>();
			
			for(int c = 0; c < numCranes; ++c) {
				cranes.add(new Crane(in.nextInt(), in.nextInt(), in.nextInt()));
				overlapping.add(new HashSet<>());
			}
			
			for(int i = 0; i < numCranes; ++i) {
				for(int j = 0; j < numCranes; ++j) {
					if(i != j && cranes.get(i).overlaps(cranes.get(j))) {
						overlapping.get(i).add(j);
						overlapping.get(j).add(i);
					}
				}
			}
			
			HashSet<Integer> notPlaced = new HashSet<>();
			int maxOverlap = 0;
			for(int i = 1; i < numCranes; ++i) {
				if(overlapping.get(i).size() > overlapping.get(maxOverlap).size()) {
					maxOverlap = i;
				}
			}
			while(overlapping.get(maxOverlap).size() != 0) {
				//System.out.println(maxOverlap);
				notPlaced.add(maxOverlap);
				for(int curr: overlapping.get(maxOverlap)) {
					overlapping.get(curr).remove(maxOverlap);
				}
				overlapping.get(maxOverlap).clear();
				
				maxOverlap = overlapping.get(0).size();
				for(int i = 1; i < numCranes; ++i) {
					if(overlapping.get(i).size() > overlapping.get(maxOverlap).size()) {
						maxOverlap = i;
					}
				}
			}
			
			int totalArea = 0;
			for(int i = 0; i < numCranes; ++i) {
				if(!notPlaced.contains(i)) {
					totalArea += cranes.get(i).area();
				}
			}
			
			System.out.println(totalArea);
		}
	}*/