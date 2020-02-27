#include <bits/stdc++.h>
using namespace std;

bool compare_pair(const pair<int, int> &a, const pair<int, int> &b) {
	if(a.first < b.first) return true;
	if(a.first > b.first) return false;
	return a.second-a.first < b.second-b.first;
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	int cases;
	cin >> cases;
	while(cases --> 0) {
		int m, p;
		cin >> m >> p;
		
		vector<pair<int, int>> orders;
		int orders_per_day[101] = {};
		int orders_per_day_no_weekend[101] = {};
		for(int i = 0; i < m; ++i) {
			int start, end;
			cin >> start >> end;
			orders.push_back(make_pair(start, end));
		}
		
		sort(orders.begin(), orders.end(), compare_pair);
		
		string status = "";
		for(int i = 0; i < m; ++i) {
			bool possible = false;
			for(int d = orders[i].first; d <= orders[i].second; ++d) {
				if(orders_per_day[d] < p/2) {
					++orders_per_day[d];
					possible = true;
					break;
				}
			}
			if(!possible) {
				status = "serious trouble";
			}
		}
		if(status != "") {
			cout << status << endl;
			continue;
		}
		
		status = "";
		for(int i = 0; i < m; ++i) {
			bool possible = false;
			for(int d = orders[i].first; d <= orders[i].second; ++d) {
				if((d%7)+1 >= 6) continue;
				if(orders_per_day_no_weekend[d] < p/2) {
					++orders_per_day_no_weekend[d];
					possible = true;
					break;
				}
			}
			if(!possible) {
				status = "weekend work";
			}
		}
		if(status != "") {
			cout << status << endl;
			continue;
		}
		
		cout << "fine" << endl;
	}
}