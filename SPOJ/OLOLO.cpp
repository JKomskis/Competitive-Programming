//http://www.spoj.com/problems/OLOLO/
#include <iostream>

int main(){
	std::ios_base::sync_with_stdio(0);
	int quantity;
	std::cin >> quantity;
	long long int unique = 0;
	long long int pyani = 0;
	for(int i = 1; i <= quantity; ++i){
		std::cin >> pyani;
		unique ^= pyani;
	}
	std::cout << unique <<std::endl;
	return 0;
}