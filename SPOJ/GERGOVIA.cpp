//http://www.spoj.com/problems/GERGOVIA/
#include <iostream>
#include <vector>
#include <cmath>

int main() {
	int n = 0;
	std::cin >> n;
	
	while(n != 0) {
		std::vector<int> buyAmts;
		std::vector<int> buyPoss;
		std::vector<int> sellAmts;
		std::vector<int> sellPoss;
		
		for(int i = 0; i < n; ++i) {
			int num = 0;
			std::cin >> num;
			if(num >= 0) {
				buyAmts.push_back(num);
				buyPoss.push_back(i);
			} else {
				sellAmts.push_back(num);
				sellPoss.push_back(i);
			}
		}
		
		long totalWork = 0;
		
		int curSellPos = 0;
		for(int b = 0; b < buyAmts.size(); ++b) {
			int s = curSellPos;
			while(buyAmts[b] != 0 && s < sellAmts.size()) {
				int min = std::min(buyAmts[b], -sellAmts[s]);
				buyAmts[b] -= min;
				sellAmts[s] += min;
				totalWork += min * ( std::abs(buyPoss[b] - sellPoss[s]) );
				
				if(sellAmts[s] == 0) {
					++curSellPos;
					++s;
				}
			}
		}
		
		std::cout << totalWork << std::endl;
		
		std::cin >> n;		
	}
	
	return 0;
}