#include <iostream>

int main(){
	int n1, n2, n3;
	std::cin >> n1 >> n2 >> n3;
	while(n1 || n2 || n3){
		int difference = n2 - n1;
		if(difference == n3 - n2){
			std::cout << "AP " << n3 + (difference) << std::endl;
		}
		else{
			std::cout << "GP " << n3 * (n3/n2) <<std::endl;
		}
		std::cin >> n1 >> n2 >> n3;
	}
	return 0;
}