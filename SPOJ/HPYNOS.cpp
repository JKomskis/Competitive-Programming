//http://www.spoj.com/problems/HPYNOS/
#include <iostream>
#include <unordered_set>

int main(){
	int input = 0;
	//for(int case_no = 1; case_no <=32; ++case_no){
		std::cin >> input;
		std::unordered_set<int> previous;
		int iterations = 0;
		
		while(previous.find(input) == previous.end() ){
			previous.insert(input);
			int n = input;
			int sum = 0;
			while(n >= 10){
				sum += (n%10) * (n%10);
				n /= 10;
			}
			sum += n * n;
			//std::cout << sum << std::endl;
			input = sum;
			++iterations;
			if(sum == 1){
				break;}
		}
		if(previous.find(input) == previous.end())
			std::cout << iterations << std::endl;
		else
			std::cout << -1 << std::endl;
	//}
	return 0;
}