#include <bits/stdc++.h>

using namespace std;

int main() {
    int T;
    cin >> T;
    while(T-- > 0) {
        int N, A, B, C;
        string input;
        cin >> N >> A >> B >> C >> input;

        char ans[100];
        for(int i = 0; i < N; ++i) {
            ans[i] = '\0';
        }
        int wins = 0;
        for(int i = 0; i < N; ++i) {
            if(input[i] == 'R' && B > 0) {
                ++wins;
                ans[i] = 'P';
                --B;
            } else if(input[i] == 'P' && C > 0) {
                ++wins;
                ans[i] = 'S';
                --C;
            } else if(input[i] == 'S' && A > 0) {
                ++wins;
                ans[i] = 'R';
                --A;
            }
        }
        if(wins >= (N+1)/2) {
            for(int i = 0; i < N; ++i) {
                if(ans[i] == '\0') {
                    if(A > 0) {
                        ans[i] = 'R';
                        --A;
                    } else if(B > 0) {
                        ans[i] = 'P';
                        --B;
                    } else {
                        ans[i] = 'S';
                        --C;
                    }
                }
            }
            cout << "YES" << endl;
            for(int i = 0; i < N; ++i) {
                cout << ans[i];
            }
            cout << endl;
        } else {
            cout << "NO" << endl;
        }
    }
}