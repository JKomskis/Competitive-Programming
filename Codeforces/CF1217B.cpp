#include <bits/stdc++.h>

using namespace std;
int main() {
    int cases;
    cin >> cases;
    while(cases-- > 0) {
        int N, X;
        cin >> N >> X;
        int d, h;
        int max_d = 0; int max_net = -2000000000;
        for(int i = 0; i < N; ++i) {
            cin >> d >> h;
            max_d = max(max_d, d);
            max_net = max(max_net, d-h);
        }

        if(max_net <= 0) {
            if(max_d >= X) {
                cout << 1 << endl;
            } else {
                cout << -1 << endl;
            }
        } else {
            int ans;
            if(X - max_d <= 0) {
                ans = 0;
            } else {
                ans = (X - max_d) / max_net;
                if((X - max_d) % max_net != 0) {
                    ++ans;
                }
            }
            ++ans;
            cout << ans << endl;
        }
    }
}