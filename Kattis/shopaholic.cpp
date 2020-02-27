#include <bits/stdc++.h>

using namespace std;

int main() {
    int N;
    cin >> N;
    long long P[200000];
    for(int i = 0; i < N; ++i) {
        cin >> P[i];
    }

    sort(begin(P), P+N, greater<int>());
    long long ans = 0;
    for(int i = 2; i < N; i += 3) {
        ans += P[i];
    }
    cout << ans << endl;
}