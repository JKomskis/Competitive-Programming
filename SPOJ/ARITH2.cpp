//http://www.spoj.com/problems/ARITH2/
#include <iostream>

int main(){
	int cases = 0;
	std::cin >> cases;
	for(int case_no = 1; case_no <= cases; ++case_no){
		long long int operand1;
		std::cin >> operand1;
		char op = 'a';
		std::cin >> op;
		while(op != '='){
			long long int operand2;
			std::cin >> operand2;
			switch(op){
				case '+':
					operand1 += operand2;
					break;
				case '-':
					operand1 -= operand2;
					break;
				case '*':
					operand1 *= operand2;
					break;
				case '/':
					operand1 /= operand2;
					break;
			}
			std::cin >> op;
		}
		std::cout << operand1 << std::endl;
	}
	return 0;
}