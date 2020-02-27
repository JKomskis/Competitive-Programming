#include <bits/stdc++.h>
using namespace std;

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	auto N = int{0};
	auto T = int{0};
	auto lastTime = int{0};
	cin >> N >> T;
	auto timeFirst = vector<pair<int, int>>{};
	for(int i = 0; i < N; ++i) {
		auto c = int{0};
		auto t = int{0};
		cin >> c >> t;
		if(t >= T) continue;
		lastTime = max(lastTime, t);
		timeFirst.push_back(make_pair(c, t));
	}
	T = min(T-1, lastTime);
		
	sort(begin(timeFirst), end(timeFirst), [](const auto &a, const auto &b) {
		if(a.second < b.second) return true;
		if(a.second > b.second) return false;
		return a.first > b.first;
	});
	
	auto pq_cmp = [](const auto &a, const auto &b) {
		if(a.first < b.first) return true;
		if(a.first > b.first) return false;
		return a.second < b.second;};
	auto pq = priority_queue<pair<int, int>, vector<pair<int, int>>, decltype(pq_cmp)>
		{end(timeFirst), end(timeFirst), pq_cmp};
	
	auto ans = int{0};
	for(auto t = int{T}, i = int{N-1}; t >= 0; --t) {
		while(i >= 0 && timeFirst[i].second >= t) {
			//cout << "pushing " << timeFirst[i].first << " " << timeFirst[i].second << endl;
			pq.push(timeFirst[i]);
			--i;
		}
		
		if(!pq.empty()){
			auto picked = pq.top();
			//cout << "picked " << picked.first << " " << picked.second << endl;
			pq.pop();
			ans += picked.first;
		}
		
	}
	
	cout << ans;
}