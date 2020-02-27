#include <bits/stdc++.h>

using namespace std;

long long N, M, T, D;
static long long adj_mat[501][501];
static bool is_repair_station[501];
static long long visited[501];

struct state {
    long long intersection;
    long long dist_left;
    long long cost_so_far;
};

int main() {
    cin >> N >> M >> T >> D;

    for(int i = 0; i < T; ++i) {
        long long t;
        cin >> t;
        is_repair_station[t] = true;
    }

    memset(adj_mat, -1, sizeof adj_mat);
    memset(visited, -1, sizeof visited);

    for(int i = 0; i < M; ++i) {
        long long src, dest, dist;
        cin >> src >> dest >> dist;

        adj_mat[src][dest] = dist;
        adj_mat[dest][src] = dist;
    }

    auto compare = [](state &a, state &b){
        if(a.cost_so_far > b.cost_so_far) return true;
        if(a.cost_so_far < b.cost_so_far) return false;
        if(a.dist_left < b.dist_left) return true;
        return false;
    };
    priority_queue<state, vector<state>, decltype(compare)> pq(compare);
    pq.push({1, D, 0});
    while(!pq.empty()) {
        state curr = pq.top();
        pq.pop();
        cout << "curr " << curr.intersection << " " << curr.dist_left << " " << curr.cost_so_far << endl;

        if(curr.intersection == N) {
            cout << curr.cost_so_far << endl;
            return 0;
        }

        if(is_repair_station[curr.intersection]) {
            curr.dist_left = D;
        }

        for(int i = 1; i <= N; ++i) {
            cout << adj_mat[curr.intersection][i] << " ";
            if(adj_mat[curr.intersection][i] != -1 && adj_mat[curr.intersection][i] <= curr.dist_left) {
                if(curr.dist_left - adj_mat[curr.intersection][i] > visited[i]) {
                    visited[i] = curr.dist_left - adj_mat[curr.intersection][i];
                    pq.push({i, curr.dist_left - adj_mat[curr.intersection][i], curr.cost_so_far + adj_mat[curr.intersection][i]});
                }
                
            }
        }
        cout << endl;
    }

    cout << "stuck" << endl;
}