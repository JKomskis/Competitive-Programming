#include <iostream>

int main(){
	for(int i = 1; i <=10; ++i){
		double quantity, diff;
		std::cin >> quantity >> diff;
		double half = double / 2;
		double half_diff = diff / 2;
		if((quantity % 2) && (diff % 2)){
			std::cout << half + half_diff << std::endl;
			std::cout << half - half_diff << std::endl;
		}
		else{
			std::cout << half + half_diff + 1 << std::endl;
			std::cout << half - half_diff << std::endl;
		}
	}
	return 0;
}