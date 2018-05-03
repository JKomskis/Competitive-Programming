//http://www.spoj.com/problems/TEST/
#include <iostream>

int main(){
	int input = 0;
	std::cin >> input;
	while(input != 42){
		std::cout << input << std::endl;
		std::cin >> input;
	}

}