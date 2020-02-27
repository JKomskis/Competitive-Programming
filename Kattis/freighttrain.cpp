#include <bits/stdc++.h>
using namespace std;

static int freight[10000];

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	int cases;
	cin >> cases;
	while(cases --> 0) {
		int N, W, L;
		cin >> N >> W >> L;
		
		for(int i = 0; i < W; ++i) {
			cin >> freight[i];
		}
		
		int lo = 1;
		int hi = N;
		int ans = N;
		while(lo <= hi) {
			int mid = lo + (hi-lo)/2;
			//cout << "mid " << mid << endl;
			
			int loco_left = L;
			int curr_car = 1;
			int curr_freight = 0;
			while(loco_left > 0 && curr_car <= N && curr_freight < W) {
				--loco_left;
				if(curr_car+mid < freight[curr_freight]) {
					curr_car = freight[curr_freight];
				} else {
					curr_car += mid;
					while(curr_freight < W && freight[curr_freight] < curr_car) ++curr_freight;
				}
			}
			if(loco_left == 0 &&
				(curr_car <= N || curr_freight < W)) {
				lo = mid+1;
			} else {
				ans = mid;
				hi = mid-1;
			}
		}
		
		cout << ans << endl;
	}
}