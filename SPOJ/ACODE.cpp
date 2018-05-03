//http://www.spoj.com/problems/ACODE/
#include <iostream>

long num_pos(char* code){
	//prime with default values
	long remove_one = 1;
	long remove_two = 1;
	long num_pos = 1;
	
	//maintain a pointer to the current digit and the digit before it
	char *last_char = code;
	++code;
	
	while(*code){
		//if the current digit is a 0, it must be bound to the previous digit, so we don't gain
		//any new possibilities
		if(*code == '0')
			num_pos = remove_two;
		
		//if the last character was a 0, then the current pair of characters can only have one option,
		//the current character cannot be combined with the 0, so we don't gain any new possibilities
		else if(*last_char == '0')
			num_pos = remove_one;
		//if the current pair of characters is between 11 and 26, not including 20, then the pair
		//can be considered combined or not combined, so we add the possibilities or removing the
		//last character or both characters in the pair
		else if((*last_char == '1') || (*last_char == '2' && *code-'1' <= 5)){
			num_pos = remove_one + remove_two;
		}
		//otherwise, the current pair of characters cannot be combined, so we gain no new possibilities
		else
			num_pos = remove_one;
		
		//increment the pair
		++last_char;
		++code;
		
		//when we move the pair forward, the number of possiblities of removing 2 characters is now
		//the number of possibilities of removing 1 character
		//and the number of possibilities of removing 1 characters is now the total number of possiblities
		remove_two = remove_one;
		remove_one = num_pos;
	}
	return num_pos;
	
	
}

int main(){
	//make a cstring to hold the input
	//max is 5000 characters, so make the array 5000 + 1 for the null terminator
	char* input = new char[5001];
	std::cin >> input;
	
	//loop until the input is 0
	while(input[0] != '0'){
		std::cout << num_pos(input) << std::endl;
		std::cin >> input;
	}
	
	delete input;
	return 0;
}