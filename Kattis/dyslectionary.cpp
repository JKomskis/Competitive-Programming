#include <bits/stdc++.h>
using namespace std;

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);

	while(cin.good()) {
		auto words = vector<string>{};
		
		auto line = string{""};
		while(getline(cin, line) && line != "") {
			words.push_back(line);
		}
		
		if(words.empty()) continue;		
		sort(begin(words), end(words), [](const auto& a, const auto& b) {
			return lexicographical_compare(a.rbegin(), a.rend(), b.rbegin(), b.rend());
		});
		
		auto max = max_element(begin(words), end(words), [](const auto& a, const auto& b) {
			return a.length() < b.length();
		})->length();
		for_each(begin(words), end(words), [&](const auto& word) {
			cout << string(max-word.length(), ' ') << word << "\n";
		});
		if(cin.good()) cout << endl;
	}
}