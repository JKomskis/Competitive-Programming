#include <bits/stdc++.h>

using namespace std;

vector<vector<int>> adj_list;
bool visited[101];

void dfs(int curr, deque<int> &topo) {
    visited[curr] = true;

    for(int neighbor: adj_list[curr]) {
        if(!visited[neighbor]) {
            dfs(neighbor, topo);
        }
    }
    topo.push_back(curr);
}

int main() {
    int N, M;
    cin >> N >> M;
    while(!(N == 0 && M == 0)) {
        adj_list.clear();
        adj_list.resize(101);
        for(int i = 0; i < M; ++i) {
            int u, v;
            cin >> u >> v;
            adj_list[u].push_back(v);
        }

        deque<int> topo;
        memset(visited, false, sizeof visited);
        for(int i = 1; i <= N; ++i) {
            if(!visited[i]) {
                dfs(i, topo);
            }
        }

        while(!topo.empty()) {
            cout << topo.back() << " ";
            topo.pop_back();
        }
        cout << endl;

        cin >> N >> M;
    }
}