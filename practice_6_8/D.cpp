#include <bits/stdc++.h>

using namespace std;

int main() {
    int N, K, M, T;
    cin >> N >> K >> M >> T;

    for(int t = 0; t < T; ++t) {
        int op, idx;
        cin >> op >> idx;
        if(op == 0) {
            int num_cut;
            if(idx < K) { // cut is left of doctor
                num_cut = idx;
                K -= num_cut;
            } else { // cut is right of doctor
                num_cut = N - idx;
            }
            N -= num_cut;
        } else {
            if(idx <= K) { // insertion to left of doctor
                ++K;
            } else { // insertion to right of doctor

            }
            ++N;
        }

        cout << N << " " << K << endl;
    }
}