#include <bits/stdc++.h>

using namespace std;

int main() {
    int Q;
    cin >> Q;
    while(Q -- > 0) {
        int N;
        cin >> N;
        unordered_set<int> set;
        int ans = 1;
        for(int i = 0; i < N; ++i) {
            int a;
            cin >> a;
            set.insert(a);
            if(set.count(a+1) == 1 || set.count(a-1) == 1) {
                ans = 2;
            }
        }
        cout << ans << endl;
    }
}