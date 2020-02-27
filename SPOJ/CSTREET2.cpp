#include <bits/stdc++.h>

using namespace std;

struct edge {
    int dest, cost;
};

bool operator>(const edge& lhs, const edge &rhs) {
    return lhs.cost > rhs.cost;
}

int prims(vector<vector<edge>> &adj_list) {
    int ans = 0;
    bool visited[1001];
    memset(visited, false, sizeof visited);
    priority_queue<edge, vector<edge>, greater<edge>> pq;
    pq.push({1, 0});
    while(!pq.empty()) {
        edge curr = pq.top();
        pq.pop();

        if(visited[curr.dest]) {
            continue;
        }
        visited[curr.dest] = true;
        for(edge &e: adj_list[curr.dest]) {
            pq.push(e);
        }

        ans += curr.cost;
    }

    return ans;
}

int main() {
    int T;
    cin >> T;
    while(T-- > 0) {
        int P, N, M;
        cin >> P >> N >> M;
        vector<vector<edge>> adj_list(1001);
        for(int m = 0; m < M; ++m) {
            int a, b, c;
            cin >> a >> b >> c;
            adj_list[a].push_back({b, c});
            adj_list[b].push_back({a, c});
        }

        cout << prims(adj_list) * P << endl;
    }
}