#include <bits/stdc++.h>
using namespace std;

int find(auto &parents, auto i) {
    if (parents[i] != i) 
        parents[i] = find(parents, parents[i]); 
  
    return parents[i]; 
} 

auto Union(auto &parents, auto x, auto y) 
{ 
    auto xroot = find(parents, x); 
    auto yroot = find(parents, y);
	
	parents[xroot] = yroot;
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	auto N = 0, M = 0;
	cin >> N >> M;
	
	auto parents = vector<int>(N+1, 0);
	for(int n = 0; n <= N; ++n) {
		parents[n] = n;
	}
	
	while(M-- > 0) {
		auto numInGroup = 0, first = 0, person = 0;
		cin >> numInGroup;
		while(numInGroup-- > 0) {
			cin >> person;
			if(first == 0) {
				first = person;
			} else {
				Union(parents, person, first);
			}
		}
	}
	
	auto count = vector<int>(N+1, 0);
	for(int n = 1; n <= N; ++n) {
		++count[find(parents, n)];
	}
	
	for(int n = 1; n <= N; ++n) {
		cout << count[find(parents, n)] << " ";
	}
}