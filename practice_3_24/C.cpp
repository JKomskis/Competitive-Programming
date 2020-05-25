#include <bits/stdc++.h>

using namespace std;

struct road {
    int dest, dist;
};

struct state {
    int pos, curr_dist, items;
};

int main() {
    int N;
    cin >> N;
    int items[101];
    for(int i = 1; i <= N; ++i) {
        cin >> items[i];
    }
    int M;
    cin >> M;
    vector<vector<road>> adj_list(N+1);
    for(int i = 0; i < M; ++i) {
        int src, dest, dist;
        cin >> src >> dest >> dist;
        adj_list[src].push_back({dest, dist});
        adj_list[dest].push_back({src, dist});
    }

    auto cmp = [](const state &a, const state &b){
        if(a.curr_dist != b.curr_dist) {
            return a.curr_dist > b.curr_dist;
        } else {
            return a.items < b.items;
        }
    };
    priority_queue<state, vector<state>, decltype(cmp)> pq(cmp);
    pq.push({1, 0, items[1]});
    bool visited[101];
    memset(visited, false, sizeof visited);
    while(!pq.empty()) {
        state curr = pq.top();
        pq.pop();
        // cout << curr.pos << " " << curr.curr_dist << " " << curr.items << endl;

        if(curr.pos == N) {
            cout << curr.curr_dist << " " << curr.items << endl;
            return 0;
        }
        
        if(visited[curr.pos]) continue;
        visited[curr.pos] = true;

        for(road neighbor: adj_list[curr.pos]) {
            if(!visited[neighbor.dest]) {
                // cout << "pushing " << neighbor.dest << " " << curr.curr_dist + neighbor.dist << endl;
                pq.push({neighbor.dest, curr.curr_dist + neighbor.dist, curr.items + items[neighbor.dest]});
            }
        }
    }

    cout << "impossible" << endl;
}