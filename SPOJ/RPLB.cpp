//http://www.spoj.com/problems/RPLB/
#include <iostream>

int get_max(int num_bushes, int* bushes, int limit){
	//make a variable one greater than limit so we can use numberings
	//1 through limit rather than 0 through limit-1
	int limit1 = limit + 1;
	//if we take bush n, we're not allowed to take bush n+1, so the last array
	//is used to hold the bushes values until we're allowed to use them again
	//once we are, we integrate them into the max array
	int *max = new int[limit1];
	int *last = new int[limit1];
	
	//prime the max and last arrays by making every element 0
	for(int i = 0; i < limit1; ++i)
		max[i] = last[i] = 0;
	
	//consider taking one bushes at a time
	for(int b = 0; b < num_bushes; ++b){
		//create and populate the curr array, which will become the new last array
		int *curr = new int[limit1];
		for(int c = 0; c < limit1; ++c){
			//if the limit is less than the bush amount, copy the max array's value
			//i.e. we can't take the berries on that bush given that capacity
			if(c < bushes[b]){
				curr[c] = max[c];
			
			//if we do have capacity to take the berries, compare the result of
			//taking the berries and leaving them, and save the greater value
			} else{
				int take = max[c-bushes[b]] + bushes[b];
				int leave = max[c];
				curr[c] = (take > leave) ? take : leave;
			}
		}
		
		//update the max array with the max of the max array and last array
		for(int i = 0; i < limit1; ++i){
			if(last[i] > max[i])
				max[i] = last[i];
		}
		
		//delete the last array and replace it with the curr array
		delete[] last;
		last = curr;
	}
	//check if checking taking the berries on the last bush is more optimal than leaving them
	return (max[limit] > last[limit]) ? max[limit] : last[limit];
}

int main(){
	int cases = 0;
	std::cin >> cases;
	for(int i = 1; i <= cases; ++i){
		//get the number of bushes and the limit
		int num_bushes = 0;
		int limit = 0;
		std::cin >> num_bushes >> limit;
		
		//get the amount of berries on each bush
		int *bushes = new int[num_bushes];
		for(int i = 0; i < num_bushes; ++i){
			std::cin >> bushes[i];
		}
		
		std::cout << "Scenario #" << i << ": " << get_max(num_bushes, bushes, limit) << std::endl;
	}
	return 0;
}