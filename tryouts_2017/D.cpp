#include <iostream>
#include <string>
#include <unordered_set>

bool is_palindrome(std::string const &str, int len, int i){
	for(int curr = 0; curr < len/2; ++curr){
		if(str[i + curr] != str[i + len - 1 - curr])
			return false;
	}
	return true;
}

int main(){
	std::string input;
	while(std::cin >> input){
		std::unordered_set<std::string> unique;
		int palindromes = 0;
		for(size_t len = 1; len <= input.size(); ++len){
			for(size_t i = 0; i <= input.size()-len; ++i){
				//std::cout << len << " " << i <<std::endl;
				std::string sub = input.substr(i ,len);
				if(is_palindrome(input, len, i) && unique.find(sub) == unique.end() ){
					++palindromes;
					//std::cout <<"inserting " << sub <<std::endl;
					unique.insert( sub );
				}
			}
		}
		std::cout << "The string '" << input << "' contains " << palindromes << " palindromes." << std::endl;
	}
	return 0;
}