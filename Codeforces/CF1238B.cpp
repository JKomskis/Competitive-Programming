#include <bits/stdc++.h>

using namespace std;

int main() {
    int T;
    cin >> T;
    long long monsters[100000];
    while(T-- > 0) {
        long long N, R;
        cin >> N >> R;
        for(int i = 0; i < N; ++i) {
            cin >> monsters[i];
        }
        sort(monsters, monsters+N);

        long long ans = 0;
        for(int i = N-1; i >= 0; --i) {
            if(monsters[i] - ans*R > 0) {
                ++ans;
            }
            while(i > 0 && monsters[i] == monsters[i-1]) {
                --i;
            }
        }

        cout << ans << endl;
    }
}