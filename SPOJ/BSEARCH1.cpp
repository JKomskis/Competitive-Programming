#include <iostream>

long long int search(long long int *nums, long long int to_find, long long int high){
	long long int low = 0;
	long long int mid = 0;
	while (low <= high){
		mid = low + (high - low) / 2;
		if(nums[mid] == to_find &&
		(mid == 0 || nums[mid-1] != to_find) ){
			return mid;
		}
		if(nums[mid] < to_find){
			low = mid+1;
		}
		else if(nums[mid] >= to_find){
			high = mid-1;
		}
	}
	return -1;
}

int main(){
	long long int n = 0;
	long long int queries = 0;
	scanf("%lld %lld", &n, &queries);
	long long int *nums = new long long int[n];
	for(long long int i = 0; i < n; ++i){
		scanf("%lld", &nums[i]);
	}
	for(long long int i = 1; i <= queries; ++i){
		long long int to_find = 0;
		scanf("%lld", &to_find);
		printf("%lld\n", search(nums, to_find, n-1) );
	}
	return 0;
}