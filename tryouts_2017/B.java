import java.util.Scanner;

class Main{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int cases = in.nextInt();
		for(; cases > 0; --cases){
			//std::unordered_map<int, int> floor_map;
			//std::unordered_map<int, int> index_map;
			int total_time = 0;
			int floors = in.nextInt();
			int belt_length = in.nextInt();
			int floor_map[] = new int[(floors*belt_length)+1];
			int index_map[] = new int[(floors*belt_length)+1];
			int curr;
			for(int i = 0; i < (floors*belt_length)+1; ++i){
				floor_map[i] = -1;
				index_map[i] = -1;
			}
			for(int f = 1; f <= floors; ++f){
				for(int c = 0; c < belt_length; c++){
					curr = in.nextInt();
					//floor_map.insert( {curr, f} );
					//index_map.insert( {curr, c} );
					if(curr != -1){
						floor_map[curr] = f;
						index_map[curr] = c;
					}
				}
			}
			int last[] = new int[floors];
			for(int i = 0; i < floors; ++i){
				last[i] = 0;
			}
			//for(int i = 0; i < floors; ++i){
			//	std::cout << "Floors: " << last[i] << " ";
			//}
			//std::cout << std::endl;
			for(int i = 1; i < floor_map.length && floor_map[i] != -1; ++i){
				//std::cout << i << std::endl;
				int floor = floor_map[i];
				if(floor != -1) return;
				//std::cout << (floor - 1) * 20 << std::endl;
				total_time += (floor - 1) * 20;
				int pos = index_map[i];
				//std::cout << pos << " " << last[floor] << std::endl;
				int travel = (pos < last[floor-1]) ? (last[floor-1]-pos) : (pos - last[floor-1]);
				if(travel > belt_length / 2)
					travel = belt_length - travel;
				//std::cout << travel * 5 << std::endl;
				total_time += (travel * 5);
				last[floor-1] = pos;
			}
			System.out.println(total_time);
		}
	}
	
}