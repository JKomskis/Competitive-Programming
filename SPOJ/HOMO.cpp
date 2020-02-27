#include <iostream>
#include <map>

int main(){
	std::ios_base::sync_with_stdio(0);
	int ops = 0;
	std::cin >> ops;
	std::map<int, int> map;
	std::string op;
	int curr = 0;
	for(; ops > 0; --ops){
		std::cin >> op;
		if(op == "insert"){
			std::cin >> curr;
			std::map<int,int>::iterator map_curr = map.find(curr);
			if(map_curr == map.end() )
				map.insert( std::pair<int,int>(curr, 1) );
			else
				map_curr->second += 1;
		}
		else if(op == "delete"){
			std::cin >> curr;
			std::map<int,int>::iterator map_curr = map.find(curr);
			if(map_curr != map.end() ){
				if(map_curr->second == 1)
					map.erase(map_curr);
				else
					map_curr->second -= 1;
			}
		}
		bool hetero = false;
		bool homo = false;
		for(std::map<int,int>::iterator iter = map.begin(); iter != map.end(); ++iter){
			if(iter->second > 1){
				homo = true;
				break;
			}
		}
		if(map.size() > 1){
			hetero = true;
		}
		if(hetero && homo){
			std::cout << "both" <<std::endl;
		} else if(!hetero && !homo){
			std::cout << "neither" << std::endl;
		} else if (hetero && !homo) {
			std::cout << "hetero" << std::endl;
		} else if (!hetero && homo) {
			std::cout << "homo" << std::endl;
		}
		
		
	}
	return true;
}