#include <bits/stdc++.h>
using namespace std;

auto isPrime(const auto num) {
	for(auto curr = 2u; curr*curr <= num; ++curr) {
		if(num%curr == 0)
			return false;
	}
	return true;
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	auto n = 0u;
	cin >> n;
	while(n != 0) {
		auto ans = 2*n;
		while(!isPrime(++ans));
		cout << ans;
		if(!isPrime(n)) {
			cout << " (" << n << " is not prime)";
		}
		cout << endl;
		
		cin >> n;
	}
}