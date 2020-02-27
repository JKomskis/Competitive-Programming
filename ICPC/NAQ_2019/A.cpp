#include <bits/stdc++.h>

using namespace std;

int main() {
    int N;
    cin >> N;
    static bool seen[201];
    int m = 0;
    for(int i = 0; i < N; ++i) {
        int n;
        cin >> n;
        seen[n] = true;
        m = max(m, n);
    }

    bool all = true;
    for(int i = 1; i <= m; ++i) {
        all &= seen[i];
    }

    if(all) {
        cout << "good job" << endl;
    } else {
        for(int i = 1; i <= m; ++i) {
            if(!seen[i]) {
                 cout << i << endl;
            }
        }
    }
}