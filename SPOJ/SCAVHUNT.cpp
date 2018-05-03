//http://www.spoj.com/problems/SCAVHUNT/
#include <iostream>
#include <unordered_map>
#include <string>
#include <deque>

int main(){
	int cases = 0;
	std::cin >> cases;
	for(int curr_case = 1; curr_case <= cases; ++curr_case){
		std::unordered_map<std::string, std::string> map;
		std::unordered_map<std::string, std::string> back_map;
		std::string str1;
		std::string str2;
		int steps = 0;
		std::cin >> steps;
		for(; steps-1 > 0; --steps){
			std::cin >> str1 >> str2;
		map.insert({str1, str2});
			back_map.insert({str2, str1});
		}
		std::deque<std::string> list;
		list.push_back(str1);
		list.push_back(str2);
		while( map.find(str2) != map.end() ){
			list.push_back( map[str2] );
			str2 = map[str2];
		}
		while( back_map.find(str1) != back_map.end() ){
			list.push_front( back_map[str1] );
			str1 = back_map[str1];
		}
		std::cout << "Scenario #" << curr_case << ":" << std::endl;
		for(std::string const &s : list){
			std::cout << s << std::endl;
		}
	}
	return 0;
}