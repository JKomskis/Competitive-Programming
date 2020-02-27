#include <iostream>
#include <string>

int main(){
	int cases = 0;
	std::cin >> cases;
	for(int curr = 1; curr <= cases; ++curr){
		size_t to_remove = 0;
		std::string str;
		std::cin >> to_remove;
		std::cin >> str;
		if(to_remove < 1 || to_remove > str.size() )
			continue;
		str.erase(to_remove-1, 1);
		std::cout << curr << " " << str << std::endl;
	}
	return 0;
}