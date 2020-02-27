#include <iostream>
#include <set>

int main() {
	std::string input;
	while(std::cin >> input) {
		std::set<std::string> palindromes;
		for(int mid = 0; mid < input.length()-1; ++mid) {
			if(input[mid-1] != input[mid+1]) {
				continue;
			}
			palindromes.insert(input.substr(mid-1, 3));
			for(int half_length = 2; mid-half_length >= 0 && mid+half_length < input.length() && input[mid-half_length] == input[mid+half_length]; ++half_length) {
				palindromes.insert(input.substr(mid-half_length, half_length*2+1));
			}
		}
		
		for(int mid = 0; mid < input.length()-1; ++mid) {
			if(input[mid] != input[mid+1]) {
				continue;
			}
			palindromes.insert(input.substr(mid, 2));
			for(int half_length = 1; mid-half_length >= 0 && mid+1+half_length < input.length() && input[mid-half_length] == input[mid+1+half_length]; ++half_length) {
				palindromes.insert(input.substr(mid-half_length, half_length*2+2));
			}
		}
		
		for(std::string palin: palindromes) {
			std::cout << palin << std::endl;
		}
		std::cout << std::endl;
	}
}