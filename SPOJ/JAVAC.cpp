//http://www.spoj.com/problems/JAVAC/
#include <iostream>
#include <string>
#include <ctype.h>

int main(){
	std::string input = "";
	while(getline(std::cin, input)){
		int style = 0; //0 = bad style, 1 = java, 2 = c++
		if( islower(input[0]) && input.find_first_of('_') == std::string::npos )
			style = 1;
		if( input.find_first_of("ABCDEFGHIJKLMNOPQRSTUVWXYZ") == std::string::npos && *(input.end()-1) != '_' && *(input.begin()) != '_' )
			style = 2;
		for(char c: input)
			if( !isalpha(c) && c!='_' )
				style = 0;
		if(style == 0){
			std::cout << "Error!" <<std::endl;
			continue;
		}
		size_t i = 1;
		for(; i < input.length(); ++i){
			if( input[i] == '_' ){
				if(input[i+1] == '_'){
					input = "Error!";
					i = 6;
				}
				input.erase(i, 1);
				input[i] = toupper(input[i]);
				continue;
			}
			else if( isupper(input[i]) ){
				input[i] = tolower(input[i]);
				input.insert(i, 1, '_');
				++i;
				continue;
			}
		}
		std::cout << input << std::endl;
	}
	return 0;
}