#include <bits/stdc++.h>

using namespace std;

int main() {
    int N, P, Q, S;
    cin >> N >> P >> Q >> S;

    vector<int> Ps(P);
    for(int i = 0; i < P; ++i) {
        cin >> Ps[i];
    }
    sort(begin(Ps), end(Ps), greater<int>());
    map<int, int> Qs;
    for(int i = 0; i < Q; ++i) {
        int num;
        cin >> num;
        ++Qs[num];
    }

    int lo = 0, hi = 1000000001, mid;
    while(lo < hi) {
        mid = (lo + hi) / 2;
        // cout << "mid " << mid << endl;
        
        int matched = 0;
        auto this_Qs = Qs;
        for(auto p: Ps) {
            // auto iter = this_Qs.lower_bound(min(p-mid, S-p));
            auto iter = this_Qs.upper_bound(min(p+mid, S-p));
            if(iter != begin(this_Qs)) --iter;
            // cout << "p " << p << " iter " << iter->first << endl;
            if(iter != end(this_Qs) && p + iter->first <= S && abs(p - iter->first) <= mid) {
                ++matched;
                --iter->second;
                if(iter->second == 0) {
                    this_Qs.erase(iter);
                }
            }
        }
        // cout << "matched " << matched << endl;

        if(matched >= N) {
            hi = mid;
        } else {
            lo = mid+1;
        }
    }

    cout << (lo == 1000000001 ? -1 : lo) << endl;

}