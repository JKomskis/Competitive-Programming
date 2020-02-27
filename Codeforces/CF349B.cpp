#include <bits/stdc++.h>

using namespace std;

int main() {
    int paint;
    cin >> paint;

    int cost[9];
    int max_digits = 0;
    int min_cost = 100000;
    for(int i = 0; i < 9; ++i) {
        cin >> cost[i];
        max_digits = max(max_digits, paint/cost[i]);
        min_cost = min(min_cost, cost[i]);
    }

    if(max_digits == 0) {
        cout << -1 << endl;
    } else {
        while(paint >= min_cost) {
            // cout << "paint " << paint << endl;
            int i = 8;
            for(; i >= 0; --i) {
                if(cost[i] > paint) continue;
                if(max_digits-1 == (paint-cost[i])/min_cost) {
                    cout << i+1;
                    // cout << "digit " << i+1 << endl;
                    paint -= cost[i];
                    --max_digits;
                    break;
                }
            }
            if(i == -1) break;
        }
        cout << endl;
    }
}