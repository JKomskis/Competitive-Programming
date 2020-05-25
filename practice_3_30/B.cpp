#include <bits/stdc++.h>

using namespace std;

int main() {
    int N;
    cin >> N;
    int p[1001];
    for(int i = 1; i <= N; ++i) {
        cin >> p[i];
    }

    for(int i = 1; i <= N; ++i) {
        bool visited[1001];
        memset(visited, false, sizeof visited);
        int curr = i;
        while(!visited[curr]) {
            visited[curr] = true;
            curr = p[curr];
        }
        cout << curr << " ";

    }
    cout << endl;
}