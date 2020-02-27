#include <bits/stdc++.h>

using namespace std;
int main() {
    int Q;
    cin >> Q;
    while(Q-- > 0) {
        int C, M, X;
        cin >> C >> M >> X;
        cout << min(C, min(M, (C+M+X)/3)) << "\n";
    }
}