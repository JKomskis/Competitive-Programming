#include <iostream>
#include <unordered_map>

int main() {
	int cases = 0;
	scanf("%i", &cases);
	
	while(cases--) {
		int num = 0;
		scanf("%i", &num);
		std::unordered_map<int, int> numbers;
		
		for(int i = 0; i < num; ++i) {
			int n;
			scanf("%i", &n);
			++numbers[n];
		}
		
		int pairs = 0;
		for(auto iter = numbers.begin(); iter != numbers.end(); ++iter) {
			for(int i = (iter->first) - 31; i <= (iter->first) + 31; ++i) {
				if(i == iter->first) {
					if(numbers[i] > 1) {
						pairs += ((iter->second) - 1) * numbers[i];
					}
				} else if(numbers.find(i) != numbers.end()) {
					pairs += iter->second * numbers[i];
				}
			}
		}
		
		printf("%i\n", pairs/2);
	}
}