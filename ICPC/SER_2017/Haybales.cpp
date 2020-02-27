#include <iostream>

int main(){
	int n = 0;
	int jump_limit = 0;
	std::cin >> n >> jump_limit;
	char temp = '\0';
	
	bool **map = new bool*[n];
	int **dp = new int*[n];
	for(int i = 0; i < n; ++i){
		map[i] = new bool[n];
		dp[i] = new int[n];
		for(int j = 0; j < n; ++j){
			std::cin >> temp;
			map[i][j] = (temp == '.');
			dp[i][j] = 2000000000;
		}
	}
	
	dp[0][0] = 0;
	
	for(int i = 0; i < n; ++i){
		for(int j = 0; j < n; ++j){
			if(!map[i][j] || (i == 0 && j == 0)) continue;
			int min = 2000000000;
			int min_j = 2000000000;
			int min_i = 2000000000;
			
			int k = ((jump_limit > j) ? j : jump_limit);
			for(; k > 0; --k){
				if(j-k >= 0 && map[i][j-k] && dp[i][j-k] < min ){
					min = dp[i][j-k];
				}
			}
			
			k = ((jump_limit > i) ? i : jump_limit);
			for(; k > 0; --k){
				if(i-k >= 0 && map[i-k][j] && dp[i-k][j] < min ){
					min = dp[i-k][j];
				}
			}
			
			dp[i][j] = 1 + min;
		}
	}
	std::cout << ((dp[n-1][n-1] >= 2000000000) ? -1 : dp[n-1][n-1]) << std::endl;
	
	return 0;
}