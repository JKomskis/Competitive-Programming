#include <bits/stdc++.h>
using namespace std;

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);

	std::pair<int, int> intervals[100] = {};
	bool used[100] = {};
	int freq[202] = {};

	int N;
	cin >> N;
	for(int i = 0; i < N; ++i) {
		cin >> intervals[i].first >> intervals[i].second;
	}
	for(int i = 0; i < N; ++i) {
		freq[intervals[i].first]++;
		freq[intervals[i].second+1]--;
	}
	
	int ans = 0;
	int left = N;
	while(left > 0) {
		++ans;
		
		int curr = 0, max = 0, max_val = -1;
		for(int i = 1; i <= 2*N; ++i) {
			curr += freq[i];
			if(curr > max_val) {
				max_val = curr;
				max = i;
			}
		}
		
		for(int i = 0; i < N; ++i) {
			if(!used[i] && intervals[i].first <= max && intervals[i].second >= max) {
				used[i] = true;
				freq[intervals[i].first]--;
				freq[intervals[i].second+1]++;
				--left;
			}
		}
	}
	cout << ans;
}