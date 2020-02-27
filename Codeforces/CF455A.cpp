#include <bits/stdc++.h>
using namespace std;

static int freq[100002];
static long long memo[100002];
static long long upper = 0;

auto solve(auto idx) {
	//cout << idx << "\n";
	if(memo[idx] != -1) {
		return memo[idx];
	}
	
	return memo[idx] = max( solve(idx+1), solve(idx+2) + (idx*freq[idx]) );
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	fill_n(freq, 100002, 0);
	fill_n(memo, 100002, -1);

	auto n = 0;
	auto num = 0ll;
	cin >> n;
	while(n--) {
		cin >> num;
		++freq[num];
		upper = max(upper, num);
	}
	
	memo[upper] = upper*freq[upper];
	memo[upper+1] = 0;
	
	cout << solve(1);
}