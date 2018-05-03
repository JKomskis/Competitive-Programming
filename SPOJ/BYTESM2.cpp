//http://www.spoj.com/problems/BYTESM2/
#include <iostream>

int stones(size_t rows, size_t cols, int **quantities){
	//create an array to hold the current max values
	//the number at each location in the array represents the max number of stones we will
	//have if we end up at that location
	int *dp = new int[cols];
	
	//to prime the array, copy the values from the first row of the quantities array
	for(size_t c = 0; c < cols; ++c){
		dp[c] = quantities[0][c];
	}
	
	int *new_max = nullptr;
	//loop once for every row in the quantities array
	for(size_t r = 1; r < rows; ++r){
		//create a new array to hold the new max values, which will eventually replace the dp array
		new_max = new int[cols];
		
		//loop through every column
		for(size_t c = 0; c < cols; ++c){
			//get the max of dp[c-1], dp[c], dp[c+1]
			//these represent the locations we could come from to end up at quantities[r][c]
			//but make sure we don't go out of bounds
			int max = 0;
			if(c != 0 && dp[c-1] > max){
				max = dp[c-1];
			}
			if(dp[c] > max)
				max = dp[c];
			if(c != cols-1 && dp[c+1] > max)
				max = dp[c+1];
			
			//add the max to the stones we get at the destination
			new_max[c] = max + quantities[r][c];
		}
		
		//replace the dp array with the new max values
		delete[] dp;
		dp = new_max;
		
	}
	
	//when we are done looping, dp contains the max stones we can have if we end up
	//at that column of the last row of the quantites array
	//loop through to find the max of the dp array
	int max = dp[0];
	for(size_t i = 1; i < cols; ++i){
		if(dp[i] > max){
			max = dp[i];
		}
	}
	
	return max;
}

int main(){
	int cases = 0;
	std::cin >> cases;
	for(; cases > 0; --cases){
		size_t rows = 0, cols = 0;
		std::cin >> rows >> cols;
		
		//create an array to hold the number of stones at each location
		int **quantities = new int*[rows];
		for(size_t r = 0; r < rows; ++r){
			quantities[r] = new int[cols];
			for(size_t c = 0; c < cols; ++c){
				std::cin >> quantities[r][c];
			}
		}
		
		std::cout << stones(rows, cols, quantities) << std::endl;
	}
	
	return 0;
}