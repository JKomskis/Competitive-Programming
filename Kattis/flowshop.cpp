#include <bits/stdc++.h>
using namespace std;

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);

	int N, M;
	cin >> N >> M;
	
	long P[1000][1000];
	long stage_free[1000] = {};
	for(int i = 0; i < N; ++i) {
		for(int j = 0; j < M; ++j) {
			cin >> P[i][j];
		}
	}
	
	for(int i = 0; i < N; ++i) {
		long curr_time = 0;
		for(int j = 0; j < M; ++j) {
			curr_time += max(0l, stage_free[j] - curr_time);
			curr_time += P[i][j];
			stage_free[j] = curr_time;
		}
		cout << curr_time;
		if(i != N-1) cout << " ";
	}
}