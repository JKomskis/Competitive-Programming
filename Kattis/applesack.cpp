#include <bits/stdc++.h>
using namespace std;

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);

	auto N = 0.0;
	auto K = 0, pos = 1;
	cin >> N >> K;
	while(N > 0) {
		N -= ceil(N/K);
		++pos;
	}
	cout << pos;
}