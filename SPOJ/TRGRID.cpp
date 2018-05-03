//http://www.spoj.com/problems/TRGRID/
#include <iostream>
int main(){
	int cases = 0;
	std::cin >> cases;
	for(int case_no = 1; case_no <= cases; ++case_no){
		int n, m;
		std::cin >> n >> m;
		/*while(n > 2 && m > 2){
			n -= 2;
			m -= 2;
		}*/
		if(n <= m){
			if((n & 1) == 1){
				std::cout << "R" << std::endl;
			}else if((n & 1) == 0){
				std::cout << "L" << std::endl;
			} 
		} else {
			if((m & 1) == 1){
				std::cout << "D" << std::endl;
			}else if((m & 1) == 0){
				std::cout << "U" << std::endl;
			}
		}
	}
	return 0;
}