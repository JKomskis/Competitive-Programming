#include <bits/stdc++.h>
using namespace std;

int main() {
	auto n = int{0};
	cin >> n;
	while(n-- > 0) {
		auto lines = int{0};
		cin >> lines;
		
		auto restaurant = string{""};
		getline(cin, restaurant); //get rid of newline
		getline(cin, restaurant);
		
		auto hasPeaSoup = false;
		auto hasPancakes = false;
		while(lines-- > 0) {
			auto line = string{""};
			getline(cin, line);
			hasPeaSoup |= (line == "pea soup");
			hasPancakes |= (line == "pancakes");
		}
		if(hasPeaSoup && hasPancakes) {
			cout << restaurant;
			return 0;
		}
	}
	cout << "Anywhere is fine I guess";
}