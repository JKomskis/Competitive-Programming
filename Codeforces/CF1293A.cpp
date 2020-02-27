#include <bits/stdc++.h>

using namespace std;

int main() {
    int t;
    cin >> t;
    while(t-- > 0) {
        int n, s, k;
        cin >> n >> s >> k;
        set<int> closed;
        for(int i = 0; i < k; ++i) {
            int f;
            cin >> f;
            closed.insert(f);
        }
        int dist = 0;
        while(true) {
            int new_floor = s + dist;
            if(new_floor <= n && closed.count(new_floor) == 0) {
                cout << dist << endl;
                break;
            }
            new_floor = s - dist;
            if(new_floor > 0 && closed.count(new_floor) == 0) {
                cout << dist << endl;
                break;
            }
            ++dist;
        }
    }
}