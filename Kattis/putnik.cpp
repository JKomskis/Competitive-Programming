#include <bits/stdc++.h>
using namespace std;

static int dist[1501][1501];
static int dp[1501][1501];
static int N;

int solve(int l, int r) {
	int next_city = max(l, r) + 1;
	if(next_city == N+1) return 0;
	
	if(dp[l][r] != 0) return dp[l][r];
	
	int opt1 = dist[next_city][l] + solve(next_city, r);
	int opt2 = dist[r][next_city] + solve(l, next_city);
	return dp[l][r] = min(opt1, opt2);
}

int main() {
	cin >> N;
	memset(dist, 0, sizeof(int) * 1501 * 1501);
	
	for(int r = 1; r <= N; ++r) {
		for(int c = 1; c <= N; ++c) {
			cin >> dist[r][c];
		}
	}
	
	cout << solve(1, 1);
}