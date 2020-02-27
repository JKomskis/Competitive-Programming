#include <bits/stdc++.h>

using namespace std;
int main() {
	int N, M;
	cin >> N >> M;
	
	bool map[2000];
	memset(map, true, sizeof(map));
	char c;
	for(int n = 0; n < N; ++n) {
		for(int m = 0; m < M; ++m) {
			cin >> c;
			map[m] &= c == '_'; 
		}
	}
	
	int num_moves = 1;
	for(int m = 0; m < M; ++m) {
		if(map[m]) {
			++num_moves;
		}
	}
	
	cout << num_moves;
}