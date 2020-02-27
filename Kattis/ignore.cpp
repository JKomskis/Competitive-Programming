#include <bits/stdc++.h>
using namespace std;

static auto digits = vector<int>{'0', '1', '2', '5', '9', '8', '6'};

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	while(cin.good()) {
		auto K = 0;
		cin >> K;
		
		auto num = string{""};
		while(K > 0) {
			num.push_back('0'+(K%7));
			K /= 7;
		}
		
		auto reversed = string{""};
		for_each(begin(num), end(num), [&](const auto c){
			reversed.push_back(digits[c-'0']);
		});
		cout << reversed << "\n";
	}
}