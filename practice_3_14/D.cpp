#include <bits/stdc++.h>

using namespace std;

int main() {
    int N;
    cin >> N;
    vector<int> mins, maxes;
    long long ans = 0;
    long long built_ins = 0;
    for(int i = 0; i < N; ++i) {
        int smin = 10000000;
        int smax = -1;
        int L;
        cin >> L;
        bool flag = true;
        for(int j = 0; j < L; ++j) {
            int num;
            cin >> num;
            if(flag && num > smin) {
                flag = false;
                ans += 2 * (N-built_ins) - 1;
                ++built_ins;
            }
            smin = min(smin, num);
            smax = max(smax, num);
        }
        if(flag) {
            mins.push_back(smin);
            maxes.push_back(smax);
        }
    }
    
    sort(begin(mins), end(mins));
    sort(begin(maxes), end(maxes));
    
    for(int i = 0; i < mins.size(); ++i) {
        auto iter = upper_bound(begin(maxes), end(maxes), mins[i]);
        ans += end(maxes) - iter;
    }
    cout << ans << endl;
}