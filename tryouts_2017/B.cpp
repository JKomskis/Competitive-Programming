#include <iostream>
//#include <unordered_map>

int main(){
	int cases = 0;
	std::cin >> cases;
	for(; cases > 0; --cases){
		//std::unordered_map<int, int> floor_map;
		//std::unordered_map<int, int> index_map;
		int total_time = 0;
		int floors = 0;
		std::cin >> floors;
		int belt_length = 0;
		std::cin >> belt_length;
		int *floor_map = new int[floors*belt_length];
		int *index_map = new int[floors*belt_length];
		int curr;
		for(int f = 1; f <= floors; ++f){
			for(int c = 0; c < belt_length; c++){
				std::cin >> curr;
				//floor_map.insert( {curr, f} );
				//index_map.insert( {curr, c} );
				if(curr != -1){
					floor_map[curr] = f;
					index_map[curr] = c;
				} else {
					floor_map[curr] = -1;
					index_map[curr] = -1;
				}
			}
		}
		int *last = new int[floors];
		for(int i = 0; i < floors; ++i){
			last[i] = 0;
		}
		//for(int i = 0; i < floors; ++i){
		//	std::cout << "Floors: " << last[i] << " ";
		//}
		//std::cout << std::endl;
		for(int i = 1; floor_map[i] != -1; ++i){
			//std::cout << i << std::endl;
			int floor = floor_map[i];
			//std::cout << (floor - 1) * 20 << std::endl;
			total_time += (floor - 1) * 20;
			int pos = index_map[i];
			//std::cout << pos << " " << last[floor] << std::endl;
			int travel = (pos < last[floor]) ? (last[floor]-pos) : (pos - last[floor]);
			if(travel > belt_length / 2)
				travel = belt_length - travel;
			//std::cout << travel * 5 << std::endl;
			total_time += (travel * 5);
			last[floor] = pos;
		}
		std::cout << total_time << std::endl;
	}
	return 0;
}


/*
#include <iostream>
//#include <unordered_map>

int main(){
	int cases = 0;
	std::cin >> cases;
	for(; cases > 0; --cases){
		//std::unordered_map<int, int> floor_map;
		//std::unordered_map<int, int> index_map;
		int total_time = 0;
		int floors = 0;
		std::cin >> floors;
		int belt_length = 0;
		std::cin >> belt_length;
		int *floor_map = new int[floors*belt_length];
		int *index_map = new int[floors*belt_length];
		//int **garage = new *int[floors];
		int curr;
		for(int f = 1; f <= floors; ++f){
			//garage[f] = new int[belt_length];
			for(int c = 0; c < belt_length; c++){
				std::cin >> curr;
				//garage[f][c] = curr;
				floor_map.insert( {curr, f} );
				index_map.insert( {curr, c} );
			}
		}
		std::cout << floors << std::endl;
		int *last = new int[floors];
		for(int i = 0; i < floors; ++i){
			last[i] = 0;
		}
		for(int i = 0; i < floors; ++i){
			std::cout << "Floors: " << last[i] << " ";
		}
		std::cout << std::endl;
		for(int i = 1; floor_map.find(i) != floor_map.end(); ++i){
			std::cout << i << std::endl;
			int floor = floor_map.at(i);
			std::cout << (floor - 1) * 20 << std::endl;
			total_time += (floor - 1) * 20;
			int pos = index_map.at(i);
			std::cout << pos << " " << last[floor] << std::endl;
			int travel = (pos < last[floor]) ? (last[floor]-pos) : (pos - last[floor]);
			if(travel > belt_length / 2)
				travel = belt_length - travel;
			std::cout << travel * 5 << std::endl;
			total_time += (travel * 5);
			last[floor] = pos;
		}
		std::cout << total_time << std::endl;
	}
	return 0;
}
*/