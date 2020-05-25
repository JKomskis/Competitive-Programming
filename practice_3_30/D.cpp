#include <bits/stdc++.h>

using namespace std;

struct category {
    int size, time;
};

int gte_not_in_set(set<int> &taken, int n) {
    int lo = 0;
    int hi = taken.size()-1;
    int mid = 0;
    auto last_iter = begin(taken);
    auto iter = begin(taken);
    while(lo <= hi) { 
        mid = lo + (hi-lo)/2;
        // cout << "lo " << lo << " hi " << hi << " mid " << mid << endl;

        advance(iter, (hi-lo)/2);
        // cout << "search " << *iter << endl;
        if(*iter == n) {
            ++n;
            lo = mid+1;
            ++iter;
            hi = taken.size() - 1;
        } else if(*iter < n) {
            last_iter = iter;
            lo = mid+1;
            ++iter;
        } else {
            iter = last_iter;
            hi = mid-1;
        }
    }
    if(iter != end(taken) && *iter == n) ++n;
    return n;
}

int main() {
    int N;
    cin >> N;
    vector<category> categories(N);
    for(int i = 0; i < N; ++i) {
        cin >> categories[i].size;
    }
    for(int i = 0; i < N; ++i) {
        cin >> categories[i].time;
    }

    sort(begin(categories), end(categories), [](const category a, const category b){
        if(a.time != b.time) {
            return a.time > b.time;
        }
        return a.size > b.size;
    });

    int ans = 0;
    set<int> taken;
    for(int i = 0; i < N; ++i) {
        int new_size = gte_not_in_set(taken, categories[i].size);
        // cout << "gte not in set " << new_size << endl;
        ans += (new_size - categories[i].size) * categories[i].time;
        taken.insert(new_size);
    }
    cout << ans << endl;
}