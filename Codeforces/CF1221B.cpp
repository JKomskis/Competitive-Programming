#include <bits/stdc++.h>

using namespace std;
int main() {
    int N;
    cin >> N;
    for(int r = 0; r < N; ++r) {
        for(int c = 0; c < N; ++c) {
            cout << ((r+c)%2 == 0 ? 'W' : 'B');
        }
        cout << endl;
    }
}