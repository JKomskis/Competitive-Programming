#include <bits/stdc++.h>

using namespace std;

int main() {
    int Q;
    cin >> Q;
    int p[200001];
    int rep[200001];
    int size[200001];
    while(Q -- > 0) {
        int N;
        cin >> N;
        for(int i = 1; i <= N; ++i) {
            cin >> p[i];
        }

        memset(rep, 0, sizeof rep);
        for(int i = 1; i <= N; ++i) {
            if(rep[i] == 0) {
                size[i] = 1;
                int idx = i;
                rep[i] = i;
                while(p[idx] != i) {
                    ++size[i];
                    rep[idx] = i;
                    idx = p[idx];
                }
            }
        }
        for(int i = 1; i <= N; ++i) {
            cout << size[rep[i]] << " ";
        }
        cout << endl;
    }
}