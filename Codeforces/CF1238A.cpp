#include <bits/stdc++.h>

using namespace std;

int main() {
    int T;
    cin >> T;
    while(T-- > 0) {
        long long x, y;
        cin >> x >> y;
        cout << ((x-y > 1) ? "YES" : "NO") << endl;
    }
}