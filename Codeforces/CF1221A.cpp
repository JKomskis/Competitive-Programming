#include <bits/stdc++.h>

using namespace std;
int main() {
    int Q;
    cin >> Q;
    while(Q -- > 0) {
        int N;
        cin >> N;
        multiset<int> s;
        for(int i = 0; i < N; ++i) {
            int n;
            cin >> n;
            s.insert(n);
        }
        for(int i = 1; i < 2048; i *= 2) {
            int count = s.count(i);
            s.erase(i);
            for(int j = 0; j < count/2; ++j) {
                s.insert(i*2);
            }
        }
        if(s.find(2048) != end(s)) {
            cout << "YES\n";
        } else {
            cout << "NO\n";
        }
    }
}