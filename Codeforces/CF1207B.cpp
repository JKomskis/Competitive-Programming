#include <bits/stdc++.h>

using namespace std;
int main() {
    int N, M;
    cin >> N >> M;

    static bool A[50][50];
    static bool B[50][50];

    int t;
    for(int n = 0; n < N; ++n) {
        for(int m = 0; m < M; ++m) {
            cin >> t;
            A[n][m] = (t == 1);
        }
    }

    vector<pair<int, int>> moves;

    for(int n = 0; n < N-1; ++n) {
        for(int m = 0; m < M-1; ++m) {
                if(A[n][m] == true
                    && A[n+1][m] == true
                    && A[n][m+1] == true
                    && A[n+1][m+1] == true) {
                        B[n][m] = true;
                        B[n+1][m] = true;
                        B[n][m+1] = true;
                        B[n+1][m+1] = true;
                        moves.push_back(make_pair(n+1, m+1));
                    }
        }
    }

    bool possible = true;
    for(int n = 0; n < N; ++n) {
        for(int m = 0; m < M; ++m) {
            if(A[n][m] != B[n][m]) {
                possible = false;
                cout << "-1\n";
                break;
            }
        }
        if(!possible) break;
    }

    if(possible) {
        cout << moves.size() << "\n";
        for(auto p: moves) {
            cout << p.first << " " << p.second << "\n";
        }
    }
}