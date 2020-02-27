import java.util.*;

public class CF1106B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numFoods = in.nextInt();
		int numCust = in.nextInt();
		
		List<Food> foods = new ArrayList<>();
		List<Food> foodMap = new ArrayList<>();
		foods.add(new Food());
		foodMap.add(foods.get(0));
		for(int i = 1; i <= numFoods; ++i) {
			foods.add(new Food());
			foods.get(i).index = i;
			foods.get(i).available = in.nextInt();
			foodMap.add(foods.get(i));
		}
		for(int i = 1; i <= numFoods; ++i) {
			foods.get(i).cost = in.nextInt();
		}
		
		Collections.sort(foods);
		/*for(Food f: foods) {
			System.out.print(f.index + " ");
		}
		System.out.println();
		*/
		int nextFood = 1;
		while(nextFood <= numFoods && foods.get(nextFood).available <= 0) {
			++nextFood;
		}
		
		for(int i = 0; i < numCust; ++i) {
			long cost = 0;
			int foodNum = in.nextInt();
			int numWanted = in.nextInt();
			
			while(numWanted > 0) {
				/*System.out.println("foodNum " + foodNum);
				System.out.print("available ");
				for(Food f: foodMap) {
					System.out.print(f.available + " ");
				}
				System.out.println();
				System.out.println("num wanted " + numWanted);
				System.out.println("next food " +  nextFood);
				System.out.println();
				*/
				
				if(foodMap.get(foodNum).available >= numWanted) {
					foodMap.get(foodNum).available -= numWanted;
					cost += (long)(foodMap.get(foodNum).cost) * numWanted;
					numWanted = 0;
				} else {
					numWanted -= foodMap.get(foodNum).available;
					cost += (long)(foodMap.get(foodNum).cost) * foodMap.get(foodNum).available;
					foodMap.get(foodNum).available = 0;
					
					if(nextFood > numFoods) {
						cost = 0;
						break;
					}
					foodNum = foods.get(nextFood).index;
					if(foodMap.get(foodNum).available <= 0) {
						nextFood += 1;
						while(nextFood <= numFoods && foods.get(nextFood).available <= 0) {
							++nextFood;
						}
					}
				}
			}
			System.out.println(cost);
		}
	}
}

class Food implements Comparable<Food>{
	public int index, available, cost;
	
	public int compareTo(Food other) {
		if(this.cost < other.cost) {
			return -1;
		} else if(this.cost > other.cost) {
			return 1;
		} else if(this.index < other.index) {
			return -1;
		} else {
			return 1;
		}
	}
}