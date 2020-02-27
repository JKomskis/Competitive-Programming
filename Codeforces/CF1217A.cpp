#include <bits/stdc++.h>

using namespace std;
int main() {
    int cases;
    cin >> cases;
    while(cases-- > 0) {
        int S, I, E;
        cin >> S >> I >> E;

        int diff = S - I;
        int min_strength = (S + I + E) / 2;
        int ans = min(S+E - min_strength, E==0?1:(E+1));
        cout << max(0, ans) << endl;

    }
}