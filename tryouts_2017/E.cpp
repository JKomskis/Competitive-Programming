#include <string>
#include <iostream>
#include <list>

int main(){
	std::list<char> input;
	std::string str;
	getline(std::cin, str);
	for(char c: str)
		input.push_back(c);
	std::list<char> sub;
	std::cin >> curr;
	while(curr != '\n'){
		sub.push_back(curr);
		std::cin >> curr;
	}
	std::cout << input.size() << " " << sub.size() <<std::endl;
	/*size_t diff = (input.size() - sub.size() );
	for(size_t i = 0; i <= diff; ++i){
		int to_remove;
		std::cin >> to_remove;
		--to_remove;
		//std::cout << i << " "<< input[to_remove] << std::endl;
		input[to_remove] = '!';
		//std::cout << input << std::endl;
		for(size_t sub_pos = 0, word_pos = 0; sub_pos < sub.size(); ++sub_pos, ++word_pos){
			while(input[word_pos] && input[word_pos] != sub[sub_pos]){
				++word_pos;
			}
			if(!input[word_pos] && sub[sub_pos]){
				std::cout << i << std::endl;
				return 0;
			}
		}
	}
	std::cout << diff << std::endl;*/
	return 0;
}

/*
std::string input;
	std::cin >> input;
	std::string sub;
	std::cin >> sub;
	size_t diff = (input.size() - sub.size() );
	for(size_t i = 0; i <= diff; ++i){
		int to_remove;
		std::cin >> to_remove;
		--to_remove;
		//std::cout << i << " "<< input[to_remove] << std::endl;
		input[to_remove] = '!';
		//std::cout << input << std::endl;
		for(size_t sub_pos = 0, word_pos = 0; sub_pos < sub.size(); ++sub_pos, ++word_pos){
			while(input[word_pos] && input[word_pos] != sub[sub_pos]){
				++word_pos;
			}
			if(!input[word_pos] && sub[sub_pos]){
				std::cout << i << std::endl;
				return 0;
			}
		}
	}
	std::cout << diff << std::endl;
*/